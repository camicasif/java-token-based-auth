package com.bnb.services.prueba;

import com.bnb.prueba.Contacto;
import com.bnb.prueba.Persona;
import com.bnb.prueba.PersonaContacto;

import java.util.List;
import java.util.Optional;

public interface ContactoService {
    List<Contacto> findAll();
    Optional<Contacto> findById(Long id);
    Contacto save(Contacto contacto);
    void deleteById(Long id);
}
