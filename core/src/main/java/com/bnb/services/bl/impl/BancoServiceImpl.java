package com.bnb.services.bl.impl;

import com.bnb.bl.Banco;
import com.bnb.repository.bl.BancoRepository;
import com.bnb.services.bl.BancoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BancoServiceImpl implements BancoService {

    @Autowired
    private BancoRepository bancoRepository;

    public List<Banco> findAll() {
        return bancoRepository.findAll();
    }

    public Optional<Banco> findById(Long id) {
        return bancoRepository.findById(id);
    }

    public Banco save(Banco banco) {
        return bancoRepository.save(banco);
    }

    public void deleteById(Long id) {
        bancoRepository.deleteById(id);
    }
}
