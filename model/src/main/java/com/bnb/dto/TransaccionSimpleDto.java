package com.bnb.dto;

import com.bnb.bl.Banco;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class TransaccionSimpleDto {

    private UUID id;
    private BigDecimal importe;

    public TransaccionSimpleDto(UUID id, BigDecimal importe){
        this.id = id;
        this.importe = importe;
    }
}
