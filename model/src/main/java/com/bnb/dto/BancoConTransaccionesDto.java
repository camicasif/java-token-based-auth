package com.bnb.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BancoConTransaccionesDto {
    private UUID bancoId;
    private String bancoNombre;
    private String bancoDescripcion;
    private List<TransaccionDto> transacciones;
}
