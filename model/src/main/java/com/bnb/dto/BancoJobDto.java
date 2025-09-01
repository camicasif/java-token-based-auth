package com.bnb.dto;

import com.bnb.bl.Banco;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BancoJobDto {

    private String codigo;
    private String abreviatura;
    private String nombre;
    private Banco.EstadoBanco estado;

}
