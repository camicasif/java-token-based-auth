package com.bnb.bl;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaccion {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;
    
    @Enumerated(EnumType.STRING)
    private Moneda moneda;
    
    private Double importe;
    
    @Enumerated(EnumType.STRING)
    private EstadoTransaccion estadoTransaccion;
    
    @ManyToOne
    @JoinColumn(name = "id_ef_origen")
    private Banco idEfOrigen;
    
    @ManyToOne
    @JoinColumn(name = "id_ef_destino")
    private Banco idEfDestino;
    
    private String glosa;

    public enum Moneda {
        BOLIVIANOS,
        DOLARES
    }

    public enum EstadoTransaccion {
        FINALIZADO,
        PENDIENTE,
        ERROR
    }
}
