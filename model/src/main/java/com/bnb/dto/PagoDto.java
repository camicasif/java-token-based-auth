package com.bnb.dto;

import com.bnb.bl.Banco;
import com.bnb.bl.Transaccion;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PagoDto {

    private BigDecimal importe;
    private String bancoOrigen;
    private String bancoDestino;
    private String nombreDestino;
    private String glosa;
    private String cuentaOrigen;
    private String cuentaDestino;



}
