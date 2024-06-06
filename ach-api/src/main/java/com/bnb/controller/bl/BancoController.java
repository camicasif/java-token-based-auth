package com.bnb.controller.bl;

import com.bnb.bl.Banco;
import com.bnb.services.bl.BancoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/bancos")
public class BancoController {

    @Autowired
    private BancoService bancoService;

    @GetMapping
    public List<Banco> getAllBancos() {
        return bancoService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Banco> getBancoById(@PathVariable Long id) {
        Optional<Banco> banco = bancoService.findById(id);
        return banco.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public Banco createBanco(@RequestBody Banco banco) {
        return bancoService.save(banco);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Banco> updateBanco(@PathVariable Long id, @RequestBody Banco bancoDetails) {
        Optional<Banco> banco = bancoService.findById(id);
        if (banco.isPresent()) {
            Banco bancoToUpdate = banco.get();
            bancoToUpdate.setNombre(bancoDetails.getNombre());
            bancoToUpdate.setDescripcion(bancoDetails.getDescripcion());
            return ResponseEntity.ok(bancoService.save(bancoToUpdate));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBanco(@PathVariable Long id) {
        bancoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
