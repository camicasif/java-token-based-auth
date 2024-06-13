package com.bnb.controller.prueba;

import com.bnb.prueba.Contacto;
import com.bnb.services.prueba.ContactoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/contactos")
public class ContactoController {

    @Autowired
    private ContactoService contactoService;

    @GetMapping
    public List<Contacto> getAllContactos() {
        return contactoService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Contacto> getContactoById(@PathVariable Long id) {
        Optional<Contacto> contacto = contactoService.findById(id);
        return contacto.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public Contacto createContacto(@RequestBody Contacto contacto) {
        return contactoService.save(contacto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Contacto> updateContacto(@PathVariable Long id, @RequestBody Contacto contactoDetails) {
        Optional<Contacto> contacto = contactoService.findById(id);
        if (contacto.isPresent()) {
            Contacto contactoToUpdate = contacto.get();
            contactoToUpdate.setNombre(contactoDetails.getNombre());
            contactoToUpdate.setTelefono(contactoDetails.getTelefono());
            contactoToUpdate.setPersonaContactos(contactoDetails.getPersonaContactos());
            return ResponseEntity.ok(contactoService.save(contactoToUpdate));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContacto(@PathVariable Long id) {
        contactoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
