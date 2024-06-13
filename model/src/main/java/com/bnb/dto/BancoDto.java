package com.bnb.dto;

import java.util.List;
import java.util.UUID;

public class BancoDto {

    private Long id;
    private String nombre;
    private List<TransaccionDto> transacciones;
    public BancoDto(Long id, String nombre) {

        this.id = id;
        this.nombre=nombre;
    }
}
