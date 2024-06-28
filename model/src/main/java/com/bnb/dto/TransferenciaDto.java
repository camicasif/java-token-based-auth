package com.bnb.dto;

import com.bnb.bl.Banco;
import com.bnb.bl.Transaccion;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TransferenciaDto {

    private UUID id;
    private BigDecimal importe;
    private String cuentaDestino;
    private String bancoDestino;
    private String nombreDestino;
    private String bancoOrigen;
    private String cuentaOrigen;
    private String nombreOrigen;
    private String glosa;


    public TransferenciaDto(UUID id, BigDecimal importe, Banco bancoOrigen){
        this.id = id;
        this.importe = importe;
//        this.bancoOrigen = new BancoDto(bancoOrigen.getId(),bancoOrigen.getNombre());
    }

    public TransferenciaDto(Transaccion transaccion, Banco bancoDestino){
        this.id = transaccion.getId();
        this.importe = transaccion.getImporte();
        this.bancoOrigen = bancoDestino.getNombre();
    }
    public TransferenciaDto(UUID id,BigDecimal importe, String glosa, String cuentaDestino,
                            String nombreDestino, String bancoDestino,
                            String bancoOrigen, String cuentaOrigen, String nombre,
                            String apellido){
        this.id = id;
        this.importe = importe;
        this.glosa = glosa;
        this.nombreDestino = nombreDestino;
        this.cuentaDestino = cuentaDestino;
        this.bancoDestino = bancoDestino;
        this.bancoOrigen = bancoOrigen;
        this.cuentaOrigen = cuentaOrigen;
        this.nombreOrigen = nombre + " "+ apellido;
    }

}
