package com.bnb.services.prueba.impl;

import com.bnb.prueba.PersonaContacto;
import com.bnb.repository.prueba.PersonaContactoRepository;
import com.bnb.services.prueba.PersonaContactoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonaContactoServiceImpl implements PersonaContactoService {

    @Autowired
    private PersonaContactoRepository personaContactoRepository;

    @Override
    public List<PersonaContacto> findAll() {
        return personaContactoRepository.findAll();
    }

    @Override
    public Optional<PersonaContacto> findById(Long id) {
        return personaContactoRepository.findById(id);
    }

    @Override
    public PersonaContacto save(PersonaContacto personaContacto) {
        return personaContactoRepository.save(personaContacto);
    }

    @Override
    public void deleteById(Long id) {
        personaContactoRepository.deleteById(id);
    }
}
