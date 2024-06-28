package com.bnb.dto;

import com.bnb.bl.Banco;
import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.UUID;
@Data
@Builder
public class BancoDto {

    private String codigo;
    private String nombre;
    //private List<TransaccionDto> transacciones;
//    public BancoDto(Long id, String nombre) {
//
//        this.id = id;
//        this.nombre=nombre;
//    }
//    public BancoDto(Banco banco){
//        this.nombre = banco.getNombre();
//        this.id = banco.getId();
//    }
}
