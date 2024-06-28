package com.bnb.dto;

import com.bnb.bl.Cuenta;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CuentaDto {

    private String id;
    private Cuenta.EstadoCuenta estadoCuenta;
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
