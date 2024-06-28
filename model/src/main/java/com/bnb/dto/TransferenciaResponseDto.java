package com.bnb.dto;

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
    private EstadoTransaccion estado;
    private String mensaje;

}
