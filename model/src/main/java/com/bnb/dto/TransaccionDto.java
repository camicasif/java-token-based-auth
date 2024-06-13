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
public class TransaccionDto {

    private UUID id;
    private BigDecimal importe;
    private String bancoOrigen;

    public TransaccionDto(UUID id, BigDecimal importe, Banco bancoOrigen){
        this.id = id;
        this.importe = importe;
//        this.bancoOrigen = new BancoDto(bancoOrigen.getId(),bancoOrigen.getNombre());
    }

    public TransaccionDto(Transaccion transaccion){
        this.id = transaccion.getId();
        this.importe = transaccion.getImporte();
        this.bancoOrigen = transaccion.getIdEfOrigen().getNombre();
    }

}
