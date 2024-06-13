package com.bnb.services.bl.impl;

import com.bnb.UserEntity;
import com.bnb.UserStatus;
import com.bnb.bl.Banco;
import com.bnb.bl.Transaccion;
import com.bnb.dto.TransaccionDto;
import com.bnb.exceptions.BadRequestException;
import com.bnb.exceptions.NotDataFoundException;
import com.bnb.repository.bl.BancoRepository;
import com.bnb.repository.bl.TransaccionRepository;
import com.bnb.services.bl.TransaccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TransaccionServiceImpl implements TransaccionService {

    @Autowired
    private TransaccionRepository transaccionRepository;
    @Autowired
    private BancoRepository bancoRepository;

    @Override

    public Page<Transaccion> filtrarTransacciones(Long idBancoDestino, BigDecimal montoMayorA,
                                                  String nombreDestino, String idCuentaOrigen,
                                                  int size, int page) {
        validateParameters(idBancoDestino, montoMayorA, nombreDestino, idCuentaOrigen, size, page);

        Pageable pageable = PageRequest.of(page, size);
//        return transaccionRepository.filtrarTransacciones(idBancoDestino, montoMayorA, nombreDestino, pageable);
        return null;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TransaccionDto> listarTransaccionesPaginadas(Pageable pageable) {
        return this.transaccionRepository.listarTransaccionePaginadas(new BigDecimal(100), pageable);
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
