package com.bnb.controller.bl;

import com.bnb.dto.BancoDto;
import com.bnb.services.bl.BancoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/df/v2")
public class ExamenController {

    @Autowired
    private BancoService bancoService;

    @GetMapping
    public ResponseEntity<String> getAllBancos() {
        return ResponseEntity.ok("hola");
    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<Banco> getBancoById(@PathVariable UUID id) {
//        Optional<Banco> banco = bancoService.findById(id);
//        return banco.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
//    }
//
//    @PostMapping
//    public Banco createBanco(@RequestBody Banco banco) {
//        return bancoService.save(banco);
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<Banco> updateBanco(@PathVariable UUID id, @RequestBody Banco bancoDetails) {
//        Optional<Banco> banco = bancoService.findById(id);
//        if (banco.isPresent()) {
//            Banco bancoToUpdate = banco.get();
//            bancoToUpdate.setNombre(bancoDetails.getNombre());
//            bancoToUpdate.setDescripcion(bancoDetails.getDescripcion());
//            return ResponseEntity.ok(bancoService.save(bancoToUpdate));
//        } else {
//            return ResponseEntity.notFound().build();
//        }
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteBanco(@PathVariable UUID id) {
//        bancoService.deleteById(id);
//        return ResponseEntity.noContent().build();
//    }
}
