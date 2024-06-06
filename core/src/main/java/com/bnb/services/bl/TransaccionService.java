package com.bnb.services.bl;

import com.bnb.bl.Transaccion;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TransaccionService {

     List<Transaccion> findAll();
     Optional<Transaccion> findById(UUID id);

     Transaccion save(Transaccion transaccion);
     void deleteById(UUID id);
}
