package com.bnb.services.prueba;

import com.bnb.prueba.Contacto;
import com.bnb.prueba.Persona;
import com.bnb.prueba.PersonaContacto;

import java.util.List;
import java.util.Optional;
public interface PersonaService {
    List<Persona> findAll();
    Optional<Persona> findById(Long id);
    Persona save(Persona persona);
    void deleteById(Long id);
}
