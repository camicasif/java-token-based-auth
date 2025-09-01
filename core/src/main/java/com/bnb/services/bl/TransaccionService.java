package com.bnb.services.bl;

import com.bnb.bl.Banco;
import com.bnb.bl.Cuenta;
import com.bnb.bl.Transaccion;
import com.bnb.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TransaccionService {
    Page<TransferenciaDto> filtrarTransaccionesExamen(String nombreDestino, String idCuentaOrigen,
                                                int size, int page);
    void updateTransaccionState(Transaccion.EstadoTransaccion estadoTransaccion,
                           UUID uuidTrans);
    Page<TransferenciaDto> filtrarTransacciones(Long idBancoDestino, BigDecimal montoMayorA,
                                                String nombreDestino, String idCuentaOrigen,
                                                int size, int page);
    Page<TransaccionDto> listarTransaccionesPaginadas(Pageable pageable);

    Transaccion guardar(PagoDto pagoDto);
    void actualizar(Transaccion tr);

    TransferenciaResponseDto insertarTransferencia(TransferenciaRequestDto transferenciaRequestDto,
                                                   Banco bancoOrigen, Banco bancoDestino);

    void procesarTransferenciaAsync(Transaccion transaccion,
                                    Cuenta cuenta);


    void getBancos();
//     List<TransaccionDto> findAll();
//     Optional<Transaccion> findById(UUID id);
//
//     Transaccion save(Transaccion transaccion);
//     void deleteById(UUID id);

//    void transferir(TransaccionDto transaccion);
}
