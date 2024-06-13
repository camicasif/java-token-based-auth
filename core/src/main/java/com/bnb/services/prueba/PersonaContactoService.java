package com.bnb.services.prueba;

import com.bnb.prueba.Contacto;
import com.bnb.prueba.Persona;
import com.bnb.prueba.PersonaContacto;

import java.util.List;
import java.util.Optional;

public interface PersonaContactoService {
    List<PersonaContacto> findAll();
    Optional<PersonaContacto> findById(Long id);
    PersonaContacto save(PersonaContacto personaContacto);
    void deleteById(Long id);
}
