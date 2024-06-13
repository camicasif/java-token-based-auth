package com.bnb.bl;

import com.bnb.AuditableEntity;
import com.bnb.UserEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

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
    @JoinColumn(name = "banco_id")
    private Banco banco;

    @Enumerated(EnumType.STRING)
    private Transaccion.Moneda moneda;

    private String descripcion;

    @Enumerated(EnumType.STRING)
    private EstadoCuenta estadoCuenta;

    public enum EstadoCuenta {
        ACTIVA,
        INACTIVA
    }
}
