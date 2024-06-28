package com.bnb.services.bl;

import com.bnb.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.UUID;

public interface TransferenciaService {

    UUID pagar(PagoDto pagoDto) throws InterruptedException;
    void validar(PagoDto pagoDto);
    void transferir() throws InterruptedException;
    TransferenciaResponseDto transferir(TransferenciaRequestDto transferenciaRequestDto) throws InterruptedException;
        TransferenciaResponseDto pagar(TransferenciaRequestFrontDto transferenciaRequestDto) throws InterruptedException;


}
