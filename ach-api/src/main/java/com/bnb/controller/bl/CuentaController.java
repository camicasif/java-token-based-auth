package com.bnb.controller.bl;

import com.bnb.dto.BancoDto;
import com.bnb.dto.CuentaDto;
import com.bnb.services.bl.BancoService;
import com.bnb.services.bl.CuentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/cuentas")
public class CuentaController {

    @Autowired
    private CuentaService cuentaService;

    @GetMapping
    public List<CuentaDto> getAllCuentas() {
        return cuentaService.findAll();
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
