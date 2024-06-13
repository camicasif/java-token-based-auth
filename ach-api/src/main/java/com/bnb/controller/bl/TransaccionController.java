package com.bnb.controller.bl;

import com.bnb.bl.Transaccion;
import com.bnb.dto.TransaccionDto;
import com.bnb.services.bl.TransaccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/transacciones")
public class TransaccionController {

    @Autowired
    private TransaccionService transaccionService;

    @GetMapping("")
    public ResponseEntity<Page<Transaccion>> filtrarTransacciones(
            @RequestParam(required = false) Long idBancoDestino,
            @RequestParam(required = false) BigDecimal montoMayorA,
            @RequestParam(required = false) String nombreDestino,
            @RequestParam(required = false) String idCuentaOrigen,
            @RequestParam(defaultValue = "100") int size,
            @RequestParam(defaultValue = "0") int page) {

        Page<Transaccion> transacciones = transaccionService.filtrarTransacciones(idBancoDestino, montoMayorA, nombreDestino, idCuentaOrigen, size, page);
        return ResponseEntity.ok(transacciones);
    }

    @GetMapping("/paginado")
    public ResponseEntity transacciones(
            @RequestParam("page") int page,
            @RequestParam("size") int size,
            @RequestParam(value = "sortBy", defaultValue = "id") String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "DESC")Sort.Direction sortDir) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDir, sortBy));

        return ResponseEntity.ok(transaccionService.listarTransaccionesPaginadas(pageable));
    }

//    @GetMapping
//    public List<TransaccionDto> getAllTransacciones() {
//        return transaccionService.findAll();
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<Transaccion> getTransaccionById(@PathVariable UUID id) {
//        Optional<Transaccion> transaccion = transaccionService.findById(id);
//        return transaccion.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
//    }
//
//    @PostMapping
//    public Transaccion createTransaccion(@RequestBody Transaccion transaccion) {
//        return transaccionService.save(transaccion);
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<Transaccion> updateTransaccion(@PathVariable UUID id, @RequestBody Transaccion transaccionDetails) {
//        Optional<Transaccion> transaccion = transaccionService.findById(id);
//        if (transaccion.isPresent()) {
//            Transaccion transaccionToUpdate = transaccion.get();
//            transaccionToUpdate.setMoneda(transaccionDetails.getMoneda());
//            transaccionToUpdate.setImporte(transaccionDetails.getImporte());
//            transaccionToUpdate.setEstadoTransaccion(transaccionDetails.getEstadoTransaccion());
//            transaccionToUpdate.setIdEfOrigen(transaccionDetails.getIdEfOrigen());
//            transaccionToUpdate.setIdEfDestino(transaccionDetails.getIdEfDestino());
//            transaccionToUpdate.setGlosa(transaccionDetails.getGlosa());
//            return ResponseEntity.ok(transaccionService.save(transaccionToUpdate));
//        } else {
//            return ResponseEntity.notFound().build();
//        }
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteTransaccion(@PathVariable UUID id) {
//        transaccionService.deleteById(id);
//        return ResponseEntity.noContent().build();
//    }
}
