package com.bnb.dto;

import com.bnb.bl.Transaccion;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TransferenciaResponseDto {

    private String codigoTransaccion;
    private Transaccion.EstadoTransaccion estado;
    private String mensaje;

}
