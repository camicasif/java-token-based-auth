package com.bnb.services.bl;

import com.bnb.bl.Cuenta;
import com.bnb.dto.BancoDto;
import com.bnb.dto.CuentaDto;

import java.util.List;

public interface CuentaService {

    List<CuentaDto> findAll();
//
//    List<BancoDto> findAll();
//
//    Optional<Banco> findById(UUID id);
//
//    Banco save(Banco banco);
//
//    void deleteById(UUID id);
}
