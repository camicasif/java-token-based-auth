package com.bnb.services.bl;

import com.bnb.bl.Transaccion;
import com.bnb.dto.TransaccionDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TransaccionService {
    Page<Transaccion> filtrarTransacciones(Long idBancoDestino, BigDecimal montoMayorA,
                                           String nombreDestino, String idCuentaOrigen,
                                           int size, int page);
    Page<TransaccionDto> listarTransaccionesPaginadas(Pageable pageable);

//     List<TransaccionDto> findAll();
//     Optional<Transaccion> findById(UUID id);
//
//     Transaccion save(Transaccion transaccion);
//     void deleteById(UUID id);

//    void transferir(TransaccionDto transaccion);
}
