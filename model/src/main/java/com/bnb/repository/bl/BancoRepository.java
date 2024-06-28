package com.bnb.repository.bl;

import com.bnb.bl.Banco;
import com.bnb.dto.BancoDto;
import com.bnb.dto.BancoTransaccionDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface BancoRepository extends JpaRepository<Banco, String> {


//    @Query("SELECT b FROM Banco b inner join fetch b.transaccionList t where t.importe > 100")
//    List<BancoDto> listar();
//

    //List<BancoDto> findBancoByDeletedFalseAndNombre(@Param("nombre") String nombre);

    List<BancoDto> findByDeletedFalseAndNombreIsContaining( String nombre);

    boolean existsByCodigo(String codigo);

    Optional<Banco> findByCodigo(String codigo);
}
