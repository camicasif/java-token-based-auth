package com.bnb.repository.prueba;

import com.bnb.prueba.PersonaContacto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonaContactoRepository extends JpaRepository<PersonaContacto, Long> {
}
