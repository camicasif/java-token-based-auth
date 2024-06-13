package com.bnb.services.prueba.impl;

import com.bnb.prueba.Contacto;
import com.bnb.repository.prueba.ContactoRepository;
import com.bnb.services.prueba.ContactoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContactoServiceImpl implements ContactoService {

    @Autowired
    private ContactoRepository contactoRepository;

    @Override
    public List<Contacto> findAll() {
        return contactoRepository.findAll();
    }

    @Override
    public Optional<Contacto> findById(Long id) {
        return contactoRepository.findById(id);
    }

    @Override
    public Contacto save(Contacto contacto) {
        return contactoRepository.save(contacto);
    }

    @Override
    public void deleteById(Long id) {
        contactoRepository.deleteById(id);
    }
}
