package com.bnb.services.bl;

import com.bnb.bl.Banco;
import com.bnb.dto.BancoDto;
import com.bnb.repository.bl.BancoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface   BancoService{

    List<BancoDto> findAll(String name);
//
//    List<BancoDto> findAll();
//
//    Optional<Banco> findById(UUID id);
//
//    Banco save(Banco banco);
//
//    void deleteById(UUID id);
}
