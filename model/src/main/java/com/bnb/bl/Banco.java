package com.bnb.bl;

import com.bnb.AuditableEntity;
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
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "banco_seq")
    @SequenceGenerator(name = "banco_seq", sequenceName = "banco_seq", allocationSize = 1)
    private Long id;

    private String nombre;

    private String descripcion;

    @OneToMany(mappedBy = "idEfOrigen", fetch = FetchType.LAZY)
    private List<Transaccion> transaccionesOrigen;

    @OneToMany(mappedBy = "idEfDestino", fetch = FetchType.LAZY)
    private List<Transaccion> transaccionesDestino;
}
