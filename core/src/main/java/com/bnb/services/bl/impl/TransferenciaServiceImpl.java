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
import com.bnb.services.bl.TransferenciaService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import static java.lang.Thread.sleep;

@Slf4j
@Service
public class TransferenciaServiceImpl implements TransferenciaService {

    @Autowired
    private TransaccionRepository transaccionRepository;
    @Autowired
    private BancoRepository bancoRepository;
    @Autowired
    private TransaccionService transaccionService;
    @Autowired
    private CuentaRepository cuentaRepository;

    @Value("${unique.id}")
    private String uniqueId;

    @Value("${external.service.url}")
    private String externalServiceUrl;

    @Autowired
    private RestTemplate restTemplate;

    @Override
    //@Transactional(noRollbackFor ={InterruptedException.class}, timeout = 2)
    @Transactional(timeout = 30)
    public UUID pagar(PagoDto pagodto) throws InterruptedException {
        validar(pagodto);

        Transaccion tr = transaccionService.guardar(pagodto);
        transferir();

        transaccionService.actualizar(tr);

        return tr.getId();
    }

    @Override
    public void validar(PagoDto pagodto) {

    }

    @Override
    public void transferir() throws InterruptedException {
//        Thread.sleep(30000);
        log.info("validar");
        sleep(60000);

    }

    @Override
    @Transactional
    public TransferenciaResponseDto transferir(TransferenciaRequestDto transferenciaRequestDto) throws InterruptedException {
        String bancoOrigenCodigo = transferenciaRequestDto.getCodigoBancoOrigen().trim();
        String bancoDestinoCodigo = transferenciaRequestDto.getCodigoBancoDestino().trim();

        Banco bancoOrigen = bancoRepository.findByCodigo(bancoOrigenCodigo)
                .orElseThrow(() -> new BadRequestException("El banco de origen no existe: " + bancoOrigenCodigo));
        Banco bancoDestino = bancoRepository.findByCodigo(bancoDestinoCodigo)
                .orElseThrow(() -> new BadRequestException("El banco destino no existe: " + bancoDestinoCodigo));

        if (isMe(bancoOrigen) || !isMe(bancoDestino)) {
            throw new BadRequestException("BNB no corresponde");
        }

        String cuentaDestinoId = transferenciaRequestDto.getCuentaDestino().trim();

        Cuenta cuenta = cuentaRepository.findById(cuentaDestinoId)
                .orElseThrow(() -> new BadRequestException("La cuenta destino no existe: " + cuentaDestinoId));

        Transaccion transaccion = Transaccion.builder()
                .moneda(Transaccion.Moneda.BOLIVIANOS)
                .importe(transferenciaRequestDto.getImporte())
                .estadoTransaccion(Transaccion.EstadoTransaccion.PENDIENTE)
                .idEfOrigen(bancoOrigen)
                .idMls(transferenciaRequestDto.getIdMls())
                .idEfDestino(bancoDestino)
                .idCuentaBNB(cuenta)
                .idCuentaExterior(transferenciaRequestDto.getCuentaDestino())
                .nombreDestino(transferenciaRequestDto.getNombreDestino())
                .glosa(transferenciaRequestDto.getGlosa())
                .build();

        try {
            transaccionRepository.save(transaccion);

            CompletableFuture.runAsync(() -> this.transaccionService.procesarTransferenciaAsync(transaccion,
                    cuenta));

            return TransferenciaResponseDto.builder().
                    codigoTransaccion(transaccion.getId().toString()).
                    estado(Transaccion.EstadoTransaccion.PROCESADO).mensaje("Transacción insertada " +
                            "con" +
                            " éxito").build();
        } catch (Exception e) {
            log.error("Error al insertar la transferencia: " + transferenciaRequestDto.getCuentaDestino() + " ");
            GlobalExceptionHandler.logExceptionDetails(e);
            return TransferenciaResponseDto.builder().
                    codigoTransaccion(transaccion.getId().toString()).
                    estado(Transaccion.EstadoTransaccion.ERROR).mensaje("Error en la transacción").build();

        }
    }
//TODO, NO ESTAS VALIDANDO AUN SI EL SERVIDOR ESTA ABAJO, NO GUARDARIA LA TRANSACION NI
// DEVOLVERIA NULL
    @Override
    @Transactional
    public TransferenciaResponseDto pagar(TransferenciaRequestFrontDto transferenciaRequestDto) throws InterruptedException {

        String bancoOrigenCodigo = transferenciaRequestDto.getCodigoBancoOrigen().trim();
        String bancoDestinoCodigo = transferenciaRequestDto.getCodigoBancoDestino().trim();

        Banco bancoOrigen = bancoRepository.findByCodigo(bancoOrigenCodigo)
                .orElseThrow(() -> new BadRequestException("El banco de origen no existe: " + bancoOrigenCodigo));
        Banco bancoDestino = bancoRepository.findByCodigo(bancoDestinoCodigo)
                .orElseThrow(() -> new BadRequestException("El banco destino no existe: " + bancoDestinoCodigo));

        if (isMe(bancoDestino) || !isMe(bancoOrigen)) {
            throw new BadRequestException("BNB no corresponde");
        }

        String cuentaOrigenId = transferenciaRequestDto.getCuentaOrigen().trim();

        Cuenta cuenta = cuentaRepository.findById(cuentaOrigenId)
                .orElseThrow(() -> new BadRequestException("La cuenta origen no existe: " + cuentaOrigenId));


        UserAuthenticationRequestDto authRequest = new UserAuthenticationRequestDto("bnb",
                "123456");
        ResponseEntity<UserAuthenticationResponseDto> authResponseEntity =
                restTemplate.postForEntity(externalServiceUrl + "/api/v1/authUser/login", authRequest,
                        UserAuthenticationResponseDto.class);

        if (authResponseEntity.getStatusCode() != HttpStatus.OK || authResponseEntity.getBody() == null || authResponseEntity.getBody().getToken() == null) {
            throw new RuntimeException("Error in authentication");
        }

        String token = authResponseEntity.getBody().getToken();

        // Set the Authorization header with the token
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(token);

        HttpEntity<TransferenciaRequestFrontDto> requestEntity = new HttpEntity<>(transferenciaRequestDto, headers);

        ResponseEntity<TransferenciaResponseDto> responseEntity =
                restTemplate.postForEntity(externalServiceUrl + "/api/v1/transferencia", requestEntity, TransferenciaResponseDto.class);

        TransferenciaResponseDto externalResponse = responseEntity.getBody();
        // Check the HTTP status code
        if (responseEntity.getStatusCode() == HttpStatus.OK && externalResponse != null) {

            log.info("Response from external service: {}", externalResponse);

            Transaccion transaccion = Transaccion.builder()
                    .moneda(Transaccion.Moneda.BOLIVIANOS)
                    .importe(transferenciaRequestDto.getImporte())
                    .estadoTransaccion(externalResponse.getEstado())
                    .idEfOrigen(bancoOrigen)
                    .idEfDestino(bancoDestino)
                    .idCuentaBNB(cuenta)
                    .idCuentaExterior(transferenciaRequestDto.getCuentaDestino())
                    .nombreDestino(transferenciaRequestDto.getNombreDestino())
                    .glosa(transferenciaRequestDto.getGlosa())
                    .build();

            try {
                if (externalResponse.getEstado().equals(Transaccion.EstadoTransaccion.PROCESADO)){
                    cuenta.setMonto(cuenta.getMonto().subtract(transaccion.getImporte()));
                    cuentaRepository.save(cuenta);
                }
                transaccionRepository.save(transaccion);

                return TransferenciaResponseDto.builder()
                        .codigoTransaccion(externalResponse.getCodigoTransaccion())
                        .estado(externalResponse.getEstado())
                        .mensaje("Transacción insertada con éxito")
                        .build();
            } catch (Exception e) {
                log.error("Error al insertar la transferencia: " + transferenciaRequestDto.getCuentaDestino() + " ");
                GlobalExceptionHandler.logExceptionDetails(e);
                return TransferenciaResponseDto.builder()
                        .codigoTransaccion(externalResponse.getCodigoTransaccion())
                        .estado(Transaccion.EstadoTransaccion.ERROR)
                        .mensaje("Error en la transacción")
                        .build();
            }

        } else {

            Transaccion transaccion = Transaccion.builder()
                    .moneda(Transaccion.Moneda.BOLIVIANOS)
                    .importe(transferenciaRequestDto.getImporte())
                    .estadoTransaccion(Transaccion.EstadoTransaccion.ERROR)
                    .idEfOrigen(bancoOrigen)
                    .idEfDestino(bancoDestino)
                    .idCuentaBNB(cuenta)
                    .idCuentaExterior(transferenciaRequestDto.getCuentaDestino())
                    .nombreDestino(transferenciaRequestDto.getNombreDestino())
                    .glosa(transferenciaRequestDto.getGlosa())
                    .build();
            transaccionRepository.save(transaccion);

            return TransferenciaResponseDto.builder()
                    .codigoTransaccion(null)
                    .estado(Transaccion.EstadoTransaccion.ERROR)
                    .mensaje("Error en el servicio externo")
                    .build();
        }

    }



    private boolean isMe(Banco banco) {
        return banco.getCodigo().equals(uniqueId);
    }


//    @Override
//    @Transactional(noRollbackFor ={NotDataFoundException.class}, timeout = 300)
//    public void transferir(TransaccionDto transaccion) throws Exception {
//        //validaciones
//        Optional<Banco> bancoOptional = this.bancoRespository.findById(1l);
//        if (!bancoOptional.isPresent()) {
//            throw new Exception(" dsadadasda");
//        }
//
//        Transaccion tr = Transaccion.builder()
//                .importe(transaccion.getImporte())
//                .banco(bancoOptional.get())
//                .estadoUsuario(EstadoUsuario.TRANSITO)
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
//
//    @Override
//    public List<TransaccionDto> listarTransacciones() {
//        return transaccionRespository.findAllTransacciones();
//    }
//    @Override
//    public List<Transaccion> listarTransacciones2() {
//        return transaccionRespository.findAllTransacciones2();
//    }
//
//    @Override
//    @Transactional(readOnly = true)
//    public Page<TransaccionDto> listarTransaccionesPaginadas(Pageable pageable) {
//        return this.transaccionRespository.listarTransaccionePaginadas(new BigDecimal(100), pageable);
//    }
//
//
//    @Override
//    @Transactional
//    public Long createTransaccion(TransaccionDto transaccion) throws Exception {
//        //validaciones
//        Optional<Banco> bancoOptional = this.bancoRespository.findById(1l);
//        if (!bancoOptional.isPresent()) {
//            throw new Exception(" dsadadasda");
//        }
//
//        Transaccion tr = Transaccion.builder()
//                .importe(transaccion.getImporte())
//                .banco(bancoOptional.get())
//                .build();
//        this.transaccionRespository.save(tr);
//
//        // Notificar por correo
//
//        return tr.getId();
//    }
//
//    @Override
//    @Transactional(propagation = Propagation.REQUIRES_NEW)
//    public void save(Transaccion transaccion) {
//        this.transaccionRespository.save(transaccion);
//    }
//
//    @Override
//    @Transactional(propagation = Propagation.REQUIRES_NEW)
//    public void update(Long id, EstadoUsuario estadoUsuario) {
//        this.transaccionRespository.udpate(estadoUsuario, id);
//    }
}
