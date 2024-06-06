package com.bnb.controller.bl;

import com.bnb.bl.Transaccion;
import com.bnb.services.bl.TransaccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/transacciones")
public class TransaccionController {

    @Autowired
    private TransaccionService transaccionService;

    @GetMapping
    public List<Transaccion> getAllTransacciones() {
        return transaccionService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transaccion> getTransaccionById(@PathVariable UUID id) {
        Optional<Transaccion> transaccion = transaccionService.findById(id);
        return transaccion.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public Transaccion createTransaccion(@RequestBody Transaccion transaccion) {
        return transaccionService.save(transaccion);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Transaccion> updateTransaccion(@PathVariable UUID id, @RequestBody Transaccion transaccionDetails) {
        Optional<Transaccion> transaccion = transaccionService.findById(id);
        if (transaccion.isPresent()) {
            Transaccion transaccionToUpdate = transaccion.get();
            transaccionToUpdate.setMoneda(transaccionDetails.getMoneda());
            transaccionToUpdate.setImporte(transaccionDetails.getImporte());
            transaccionToUpdate.setEstadoTransaccion(transaccionDetails.getEstadoTransaccion());
            transaccionToUpdate.setIdEfOrigen(transaccionDetails.getIdEfOrigen());
            transaccionToUpdate.setIdEfDestino(transaccionDetails.getIdEfDestino());
            transaccionToUpdate.setGlosa(transaccionDetails.getGlosa());
            return ResponseEntity.ok(transaccionService.save(transaccionToUpdate));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaccion(@PathVariable UUID id) {
        transaccionService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
