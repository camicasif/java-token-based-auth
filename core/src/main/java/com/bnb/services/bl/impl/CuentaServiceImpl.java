package com.bnb.services.bl.impl;

import com.bnb.bl.Transaccion;
import com.bnb.dto.CuentaDto;
import com.bnb.dto.PagoDto;
import com.bnb.dto.TransaccionDto;
import com.bnb.dto.TransferenciaDto;
import com.bnb.exceptions.BadRequestException;
import com.bnb.repository.CuentaRepository;
import com.bnb.repository.bl.BancoRepository;
import com.bnb.repository.bl.TransaccionRepository;
import com.bnb.services.bl.CuentaService;
import com.bnb.services.bl.TransaccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class CuentaServiceImpl implements CuentaService {

    @Autowired
    private CuentaRepository cuentaRepository;

    @Override
    @Transactional(readOnly = true)
    public List<CuentaDto> findAll() {
        return null;
        //return this.cuentaRepository.findByDeletedFalseAndEstadoCuenta_Activa();
    }


}
