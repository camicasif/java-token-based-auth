package com.bnb;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Comment;
import org.hibernate.annotations.UuidGenerator;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
@Comment("Esta tabla es para almacenar información del usuario")
public class UserEntity extends AuditableEntity implements UserDetails {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    @Comment("Nombre del usuario")
    @Column(name = "name", length = 60, nullable = false)
    private String name;

    @Comment("Apellido Paterno del usuario")
    @Column(name = "firstName", length = 60, nullable = false)
    private String firstName;

    @Comment("Apellido Materno del usuario")
    @Column(name = "secondName", length = 60, nullable = true)
    private String secondName;

    @Comment("Correo electrónico del usuario")
    @Column(name = "email", length = 100, nullable = false, unique = true)
    private String email;

    @Comment("Dirección del usuario")
    @Column(name = "address", length = 255, nullable = false)
    private String address;

    @Comment("Número de celular del usuario")
    @Column(name = "phone", length = 20, nullable = false)
    private String phone;

    @Comment("Contraseña del usuario")
    @Column(name = "password", length = 250, nullable = false)
    private String password;

    @Comment("Estado del usuario")
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private UserStatus estado;

    @Comment("CI del usuario")
    @Column(name = "ci", nullable = false)
    private int ci;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        List<SimpleGrantedAuthority> authorities = new ArrayList<>();
        authorities.add(new SimpleGrantedAuthority("ROLE_ROOT"));
        return authorities;
    }

    @Override
    public String getUsername() {
        return this.email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return false;
    }

    @Override
    public boolean isAccountNonLocked() {
        return this.estado == UserStatus.ACTIVO;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
