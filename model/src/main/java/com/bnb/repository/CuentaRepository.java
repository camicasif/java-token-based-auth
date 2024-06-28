package com.bnb.repository;

import com.bnb.UserEntity;
import com.bnb.bl.Cuenta;
import com.bnb.dto.CuentaDto;
import com.bnb.dto.UserRespDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import javax.swing.undo.CannotUndoException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CuentaRepository extends JpaRepository<Cuenta, String> {


//    List<CuentaDto> findByDeletedFalseAndEstadoCuenta_A();
    boolean existsById(String id);
    Optional<Cuenta> findById(String id);




}
