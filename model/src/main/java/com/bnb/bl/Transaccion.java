package com.bnb.bl;

import com.bnb.AuditableEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;
import java.util.UUID;

@EqualsAndHashCode(callSuper = true)
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaccion extends AuditableEntity {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    @Enumerated(EnumType.STRING)
    private Moneda moneda;

    private BigDecimal importe;

    @Enumerated(EnumType.STRING)
    private EstadoTransaccion estadoTransaccion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_ef_origen")
    private Banco idEfOrigen;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_ef_destino")
    private Banco idEfDestino;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cuenta_bnb")
    private Cuenta idCuentaBNB;


    private String idCuentaExterior;
    private String nombreDestino;

    private String glosa;

    private UUID idMls;

    public enum Moneda {
        BOLIVIANOS,
        DOLARES
    }

    public enum EstadoTransaccion {
        PROCESADO,
        PENDIENTE,
        ERROR,
        EN_TRANSITO,
        TRANSACCION_NO_ENCONTRADA
    }
}
