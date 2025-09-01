package com.bnb.services.bl.impl;

import com.bnb.bl.Banco;
import com.bnb.bl.Cuenta;
import com.bnb.bl.Transaccion;
import com.bnb.dto.*;
import com.bnb.exceptions.BadRequestException;
import com.bnb.exceptions.GlobalExceptionHandler;
import com.bnb.repository.CuentaRepository;
import com.bnb.repository.bl.BancoRepository;
import com.bnb.repository.bl.TransaccionRepository;
import com.bnb.services.bl.TransaccionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.*;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
public class TransaccionServiceImpl implements TransaccionService {

    @Autowired
    private TransaccionRepository transaccionRepository;
    @Autowired
    private BancoRepository bancoRepository;

    @Autowired
    private CuentaRepository cuentaRepository;

    @Value("${unique.id}")
    private String uniqueId;

    @Value("${external.service.url}")
    private String externalServiceUrl;

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public Page<TransferenciaDto> filtrarTransaccionesExamen(String nombreDestino, String idCuentaOrigen, int size, int page) {
        Pageable pageable = PageRequest.of(page, size);
        return transaccionRepository.filtrarTransaccionesExamen(nombreDestino, idCuentaOrigen,
                pageable);
    }
    @Override
    @Transactional
    public void updateTransaccionState(Transaccion.EstadoTransaccion estadoTransaccion,
                                       UUID uuidTrans){
      transaccionRepository.udpateTransaccion(estadoTransaccion,uuidTrans);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TransferenciaDto> filtrarTransacciones(Long idBancoDestino, BigDecimal montoMayorA,
                                                       String nombreDestino, String idCuentaOrigen,
                                                       int size, int page) {
        validateParameters(idBancoDestino, montoMayorA, nombreDestino, idCuentaOrigen, size, page);

        Pageable pageable = PageRequest.of(page, size);
        return transaccionRepository.filtrarTransacciones(idBancoDestino, montoMayorA,
                nombreDestino, idCuentaOrigen,pageable);
//        return null;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TransaccionDto> listarTransaccionesPaginadas(Pageable pageable) {
        return this.transaccionRepository.listarTransaccionePaginadas(new BigDecimal(100), pageable);
    }

    @Override
    //@Transactional(propagation = Propagation.REQUIRES_NEW)
    public Transaccion guardar(PagoDto pagoDto) {
        Transaccion tr = new Transaccion();
        tr.setGlosa(pagoDto.getGlosa());
        tr.setImporte(new BigDecimal(100));
        tr.setEstadoTransaccion(Transaccion.EstadoTransaccion.PENDIENTE);
        tr.setMoneda(Transaccion.Moneda.BOLIVIANOS);
        tr.setIdCuentaExterior(pagoDto.getCuentaDestino());
        transaccionRepository.save(tr);
        return tr;
    }

    @Override
    //@Transactional(propagation = Propagation.REQUIRES_NEW)
    public void actualizar(Transaccion tr) {
        tr.setEstadoTransaccion(Transaccion.EstadoTransaccion.EN_TRANSITO);
        transaccionRepository.save(tr);
    }

    @Override
    @Transactional
    public TransferenciaResponseDto insertarTransferencia(TransferenciaRequestDto transferenciaRequestDto,
                                                          Banco bancoOrigen, Banco bancoDestino)
    {
        String cuentaDestinoId = transferenciaRequestDto.getCuentaDestino().trim();

        Cuenta cuenta = cuentaRepository.findById(cuentaDestinoId)
                .orElseThrow(() -> new BadRequestException("La cuenta destino no existe: " + cuentaDestinoId));

        Transaccion transaccion = Transaccion.builder()
                .moneda(Transaccion.Moneda.BOLIVIANOS)
                .importe(transferenciaRequestDto.getImporte())
                .estadoTransaccion(Transaccion.EstadoTransaccion.PENDIENTE)
                .idEfOrigen(bancoOrigen)
                .idEfDestino(bancoDestino)
                .idCuentaBNB(cuenta)
                .idCuentaExterior(transferenciaRequestDto.getCuentaDestino())
                .nombreDestino(transferenciaRequestDto.getNombreDestino())
                .glosa(transferenciaRequestDto.getGlosa())
                .build();

        try{
            transaccionRepository.save(transaccion);

        }catch (Exception e){
            log.error("Error al insertar la transferencia: " + transferenciaRequestDto.getCuentaDestino() + " ");
            GlobalExceptionHandler.logExceptionDetails(e);
            return TransferenciaResponseDto.builder().
                    codigoTransaccion(transaccion.getId().toString()).
                    estado(Transaccion.EstadoTransaccion.ERROR).mensaje("Error en la transacción").build();

        }


        return TransferenciaResponseDto.builder().
                codigoTransaccion(transaccion.getId().toString()).
                estado(Transaccion.EstadoTransaccion.PROCESADO).mensaje("Transacción insertada con " +
                        "éxito").build();

    }

    @Override
    @Transactional
    @Async
    public void procesarTransferenciaAsync(Transaccion transaccion,
                                           Cuenta cuenta) {
        try {
            // Dormir por 10 segundos
            Thread.sleep(10000);

            // Autenticar y obtener el token
            UserAuthenticationRequestDto authRequest = new UserAuthenticationRequestDto("bnb",
                    "123456");
            ResponseEntity<UserAuthenticationResponseDto> authResponseEntity =
                    restTemplate.postForEntity(externalServiceUrl + "/api/v1/authUser/login", authRequest,
                            UserAuthenticationResponseDto.class);

            HttpHeaders headers = getHttpHeaders(authResponseEntity);

            HttpEntity<Void> requestEntity = new HttpEntity<>(headers);

            // Hacer una petición GET a /api/v1/transferencia/{idTransferencia}
            ResponseEntity<TransferenciaResponseDto> responseEntity = restTemplate.exchange(
                    externalServiceUrl + "/api/v1/transferencia/" + transaccion.getIdMls(),
                    HttpMethod.GET, requestEntity, TransferenciaResponseDto.class);

            TransferenciaResponseDto externalResponse = responseEntity.getBody();

            if (responseEntity.getStatusCode() == HttpStatus.OK && externalResponse != null ) {
                if (Transaccion.EstadoTransaccion.PROCESADO.equals(externalResponse.getEstado())){
                    cuenta.setMonto(cuenta.getMonto().add(transaccion.getImporte()));
                    cuentaRepository.save(cuenta);

                }

                transaccion.setEstadoTransaccion(externalResponse.getEstado());
                transaccionRepository.save(transaccion);
            }
            else {
                transaccion.setEstadoTransaccion(Transaccion.EstadoTransaccion.ERROR);
                transaccionRepository.save(transaccion);
            }
        } catch (Exception e) {
            log.error("Error al procesar la transferencia asincrónica: ", e);
            GlobalExceptionHandler.logExceptionDetails(e);

        }
    }

    private static HttpHeaders getHttpHeaders(ResponseEntity<UserAuthenticationResponseDto> authResponseEntity) {
        if (authResponseEntity.getStatusCode() != HttpStatus.OK || authResponseEntity.getBody() == null || authResponseEntity.getBody().getToken() == null) {
            throw new RuntimeException("Error in authentication");
        }

        String token = authResponseEntity.getBody().getToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(token);
        return headers;
    }

    private void validateParameters(Long idBancoDestino, BigDecimal montoMayorA,
                                    String nombreDestino, String idCuentaOrigen, int size,
                                    int page) {
        if (size <= 0) {
            throw new BadRequestException("Size must be greater than zero");
        }
        if (page < 0) {
            throw new BadRequestException("Page number must be zero or greater");
        }
        if (montoMayorA != null && montoMayorA.compareTo(BigDecimal.ZERO) < 0) {
            throw new BadRequestException("Amount must be greater than or equal to zero");
        }
    }


    @Override
    public void getBancos(){
        UserAuthenticationRequestDto authRequest = new UserAuthenticationRequestDto("bnb",
                "123456");
        ResponseEntity<UserAuthenticationResponseDto> authResponseEntity =
                restTemplate.postForEntity(externalServiceUrl + "/api/v1/authUser/login", authRequest,
                        UserAuthenticationResponseDto.class);

        HttpHeaders headers = getHttpHeaders(authResponseEntity);

        HttpEntity<Void> requestEntity = new HttpEntity<>(headers);

        ResponseEntity<List<BancoJobDto>> responseEntity = restTemplate.exchange(
                externalServiceUrl + "/api/v1/bancos",
                HttpMethod.GET,
                requestEntity,
                new ParameterizedTypeReference<List<BancoJobDto>>() {}
        );

        List<BancoJobDto> externalResponse = responseEntity.getBody();
        if (externalResponse != null) {
            for (BancoJobDto bancoJobDto : externalResponse) {
                actualizarBanco(bancoJobDto); // Guardar cada banco en el repositorio
            }
        }

    }

    public void actualizarBanco(BancoJobDto bancoJobDto){
        Optional<Banco> banco = this.bancoRepository.findById(bancoJobDto.getCodigo());
        if (banco.isEmpty()){
            Banco newBanco = new Banco();
            newBanco.setCodigo(newBanco.getCodigo());
            newBanco.setAbreviatura(newBanco.getAbreviatura());
            newBanco.setNombre(newBanco.getNombre());
            newBanco.setEstado(newBanco.getEstado());
            this.bancoRepository.save(newBanco);
            return;
        }
        Banco bancoEntity = banco.get();
        if (bancoEntity.getEstado()==null){
            bancoEntity.setEstado(bancoJobDto.getEstado());
            this.bancoRepository.save(bancoEntity);
        }
        if (!bancoEntity.getEstado().equals(bancoJobDto.getEstado())){
            bancoEntity.setEstado(bancoJobDto.getEstado());
            this.bancoRepository.save(bancoEntity);
        }

    }

//
//    public List<TransaccionDto> findAll() {
//        Pageable topTen = PageRequest.of(0, 10);
//        Page<TransaccionDto> transaccionesPage = transaccionRepository.findByImporteGreaterThan(topTen);
//        return transaccionesPage.getContent();
//    }
//
//    public Optional<Transaccion> findById(UUID id) {
//        return transaccionRepository.findById(id);
//    }
//
//    public Transaccion save(Transaccion transaccion) {
//        return transaccionRepository.save(transaccion);
//    }
//
//    public void deleteById(UUID id) {
//        transaccionRepository.deleteById(id);
//    }
//
//    @Override
//    @Transactional(noRollbackFor ={NotDataFoundException.class}, timeout = 300)
//    public void transferir(TransaccionDto transaccion) throws Exception {
//        //validaciones
//        Optional<Banco> bancoOptional = this.bancoRepository.findById(1l);
//        if (!bancoOptional.isPresent()) {
//            throw new Exception(" dsadadasda");
//        }
//
//        Transaccion tr = Transaccion.builder()
//                .importe(transaccion.getImporte())
//                .idEfOrigen(bancoOptional.get())
//                .estadoTransaccion(Transaccion.EstadoTransaccion.TRANSITO)
//                .build();
//        this.transaccionService.save(tr);
//
//
//        try {
//            /// envio la transaccion a la otra entidad financiera 1 minuto
//
//        }catch (Exception e){
//            this.transaccionService.update(tr.getId(), EstadoUsuario.ERROR);
//            throw new NotDataFoundException(" NO se realizo la trasaccion");
//        }
//        this.transaccionService.update(tr.getId(), EstadoUsuario.PROCESADO);
//        // Notificar por correo
//    }
}
