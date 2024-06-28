package com.bnb.bl;

import com.bnb.AuditableEntity;
import com.bnb.UserEntity;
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
public class Cuenta extends AuditableEntity {

    @Id
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "banco_codigo")
    private Banco banco;

    @Enumerated(EnumType.STRING)
    private Transaccion.Moneda moneda;

    private String descripcion;

    @Enumerated(EnumType.STRING)
    private EstadoCuenta estadoCuenta;

    private BigDecimal monto;


    public enum EstadoCuenta {
        ACTIVA,
        INACTIVA
    }
}
