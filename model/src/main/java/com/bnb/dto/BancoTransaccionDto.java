package com.bnb.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BancoTransaccionDto {
    private UUID bancoId;
    private String bancoNombre;
    private String bancoDescripcion;
    private UUID transaccionId;
    private BigDecimal importe;
    private String glosa;
}
