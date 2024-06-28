package com.bnb.bl;

import com.bnb.AuditableEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.util.List;
import java.util.UUID;

@EqualsAndHashCode(callSuper = true)
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Banco  extends AuditableEntity {

    @Id
    private String codigo;

    private String nombre;

    private String abreviatura;

    private EstadoBanco estado;

    @JsonIgnore
    @OneToMany(mappedBy = "idEfOrigen", fetch = FetchType.LAZY)
    private List<Transaccion> transaccionesOrigen;

    @JsonIgnore
    @OneToMany(mappedBy = "idEfDestino", fetch = FetchType.LAZY)
    private List<Transaccion> transaccionesDestino;

    public enum EstadoBanco {
        ACTIVO,
        INACTIVA
    }
}
