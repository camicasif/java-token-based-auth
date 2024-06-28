package com.bnb.services.bl.impl;

import com.bnb.bl.Banco;
import com.bnb.dto.BancoDto;
import com.bnb.dto.BancoTransaccionDto;
import com.bnb.repository.bl.BancoRepository;
import com.bnb.services.bl.BancoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BancoServiceImpl implements BancoService {

    @Autowired
    private BancoRepository bancoRepository;

    public List<BancoDto> findAll(String name) {
        return bancoRepository.findByDeletedFalseAndNombreIsContaining(name);
    }
//
//    public Optional<Banco> findById(UUID id) {
//        return bancoRepository.findById(id);
//    }
//
//    public Banco save(Banco banco) {
//        return bancoRepository.save(banco);
//    }
//
//    public void deleteById(UUID id) {
//        bancoRepository.deleteById(id);
//    }
//
//    public List<BancoTransaccionDto> findTop10BancosWithTransacciones() {
////        PageRequest topTen = PageRequest.of(0, 10);
////        Page<BancoTransaccionDto> bancosPage = bancoRepository.findTop10BancosWithTransacciones(topTen);
////        return bancosPage.getContent();
//        return null;
//    }

}
