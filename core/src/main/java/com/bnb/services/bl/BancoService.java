package com.bnb.services.bl;

import com.bnb.bl.Banco;
import com.bnb.repository.bl.BancoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

public interface   BancoService{

    List<Banco> findAll();

    Optional<Banco> findById(Long id);

    Banco save(Banco banco);

    void deleteById(Long id);
}
