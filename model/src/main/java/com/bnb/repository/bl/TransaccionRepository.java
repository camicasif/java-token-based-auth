package com.bnb.repository.bl;

import com.bnb.bl.Transaccion;
import com.bnb.dto.BancoTransaccionDto;
import com.bnb.dto.TransaccionDto;
import com.bnb.dto.TransaccionSimpleDto;
import com.bnb.dto.TransferenciaDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Repository
public interface TransaccionRepository extends JpaRepository<Transaccion, UUID> {

//    @Query("SELECT new com.bnb.dto.TransaccionDto(t.id, t.importe, t.idEfOrigen) FROM Transaccion t JOIN t.idEfOrigen WHERE t.importe > 100")
//    Page<TransaccionDto> findByImporteGreaterThan(Pageable pageable);
//
//    @Query("SELECT new com.bnb.dto.BancoTransaccionDto(b.id, b.nombre, b.descripcion, t.id, t.importe, t.glosa) " +
//            "FROM Banco b JOIN Transaccion t ON b.id = t.idEfOrigen.id " +
//            "WHERE t.importe > 100")
//    Page<BancoTransaccionDto> findTop10BancosWithTransacciones(Pageable pageable);
//
//    @Query("SELECT new com.bnb.dto.TransaccionSimpleDto(t.id, t.importe) " +
//            "FROM Transaccion t " +
//            "WHERE t.idEfOrigen.id = :bancoId AND t.importe > 100")
//    List<TransaccionSimpleDto> findTop10TransaccionesByBancoId(UUID bancoId, Pageable pageable);
//
//
//
//
//    @Query(value = "SELECT t FROM Transaccion t INNER JOIN FETCH Banco b on t.bancoOri.id = b.id " +
//            "WHERE t.importe > :pImporte",
//            countQuery = "SELECT count(t) FROM Transaccion t INNER JOIN Banco b on t.banco.id = b.id WHERE t.importe >:pImporte")
//    Page<TransaccionDto> listarTransaccionePaginadas(
//            @Param("pImporte") BigDecimal pImporte,
//            Pageable pageable);
//    @Query("SELECT t " +
//            "FROM Transaccion t INNER JOIN fetch t.banco b " +
//            "WHERE t.importe > 100")
//    List<Transaccion> findAllTransacciones2();
//
//    @Query("SELECT t " +
//            "FROM Transaccion t INNER JOIN fetch Banco b on t.banco.id = b.id " +
//            "WHERE t.importe > 100")
//    List<Transaccion> findAllTransacciones3();
//
//
//    @Query(value = "SELECT t FROM Transaccion t INNER JOIN fetch Banco b on t.banco.id = b.id WHERE t.importe > :pImporte",
//            countQuery = "SELECT count(t) FROM Transaccion t INNER JOIN Banco b on t.banco.id = b.id WHERE t.importe >:pImporte")
//    Page<TransaccionDto> listarTransaccionePaginadas(
//            @Param("pImporte") BigDecimal pImporte,
//            Pageable pageable);

    @Query("SELECT new com.bnb.dto.TransferenciaDto(t.id,t.importe,t.glosa, t.idCuentaExterior,t" +
            ".nombreDestino,b" +
            ".nombre,o.nombre, c.id,u.name,u.firstName) FROM " +
            "Transaccion t " +
            "INNER JOIN  Banco b on t.idEfDestino.codigo = b.codigo " +
            "INNER JOIN  Banco o on t.idEfOrigen.codigo = o.codigo " +
            "INNER JOIN  Cuenta c on t.idCuentaBNB.id = c.id " +
            "INNER JOIN  UserEntity u on c.user.id = u.id " +

            "WHERE (:idCuentaOrigen IS NULL OR c.id = :idCuentaOrigen) " +
            "AND (:nombreDestino IS NULL OR t.nombreDestino LIKE CONCAT('%', CAST(:nombreDestino " +
            "AS string), '%')) ")
    Page<TransferenciaDto> filtrarTransaccionesExamen(@Param("nombreDestino") String nombreDestino,
                                                @Param("idCuentaOrigen") String idCuentaOrigen,
                                                Pageable pageable);

    @Modifying
    @Query("UPDATE Transaccion t SET t.estadoTransaccion =:tEstado  WHERE t.id =:tId")
    void udpateTransaccion(@Param("tEstado")Transaccion.EstadoTransaccion estadoTransaccion,
                 @Param("tId") UUID id);





    @Query("SELECT new com.bnb.dto.TransferenciaDto(t.id,t.importe,t.glosa, t.idCuentaExterior,t" +
            ".nombreDestino,b" +
            ".nombre,o.nombre, c.id,u.name,u.firstName) FROM " +
            "Transaccion t " +
            "INNER JOIN  Banco b on t.idEfDestino.codigo = b.codigo " +
            "INNER JOIN  Banco o on t.idEfOrigen.codigo = o.codigo " +
            "INNER JOIN  Cuenta c on t.idCuentaBNB.id = c.id " +
            "INNER JOIN  UserEntity u on c.user.id = u.id " +

            "WHERE (:idBancoDestino IS NULL OR b.codigo = :idBancoDestino) " +
            "AND (:montoMayorA IS NULL OR t.importe > :montoMayorA) " +
            "AND (:idCuentaOrigen IS NULL OR c.id = :idCuentaOrigen)" +
            "AND (:nombreDestino IS NULL OR t.nombreDestino LIKE CONCAT('%', CAST(:nombreDestino " +
            "AS string), '%')) ")
    Page<TransferenciaDto> filtrarTransacciones(@Param("idBancoDestino") Long idBancoDestino,
                                                @Param("montoMayorA") BigDecimal montoMayorA,
                                                @Param("nombreDestino") String nombreDestino,
                                                @Param("idCuentaOrigen") String idCuentaOrigen,
                                                Pageable pageable);

    @Query(value = "SELECT t FROM Transaccion t INNER JOIN FETCH Banco b on t.idEfOrigen.codigo =" +
            " b" +
            ".codigo" +
            " WHERE" +
            " t.importe > :pImporte",
            countQuery = "SELECT count(t) FROM Transaccion t INNER JOIN Banco b on t.idEfOrigen" +
                    ".codigo" +
                    " = b.codigo WHERE t.importe >:pImporte")
    Page<TransaccionDto> listarTransaccionePaginadas(
            @Param("pImporte") BigDecimal pImporte,
            Pageable pageable);
//    @Query(value = "SELECT t FROM Transaccion t INNER JOIN FETCH Banco b on t.idEfOrigen.id = b.id WHERE" +
//            " t.importe > :pImporte",
//            countQuery = "SELECT count(t) FROM Transaccion t INNER JOIN Banco b on t.idEfOrigen.id = b.id WHERE t.importe >:pImporte")
//    Page<TransaccionDto> filtrarTransacciones(
//            @Param("pImporte") BigDecimal pImporte,
//            Pageable pageable);

//
//
//    @Query("SELECT new com.laredo.dto.TransaccionDto(t.id, t.importe, b.id, b.nombre) " +
//            "FROM Transaccion t INNER JOIN t.banco b " +
//            "WHERE t.importe > 100")
//    List<TransaccionDto> findAllTransacciones();
//
//    @Query("SELECT t " +
//            "FROM Transaccion t INNER JOIN fetch t.banco b " +
//            "WHERE t.importe > 100")
//    List<Transaccion> findAllTransacciones2();
//
//    @Query("SELECT t " +
//            "FROM Transaccion t INNER JOIN fetch Banco b on t.banco.id = b.id " +
//            "WHERE t.importe > 100")
//    List<Transaccion> findAllTransacciones3();
//
//
//    @Query(value = "SELECT t FROM Transaccion t INNER JOIN FETCH Banco b on t.banco.id = b.id WHERE t.importe > :pImporte",
//            countQuery = "SELECT count(t) FROM Transaccion t INNER JOIN Banco b on t.banco.id = b.id WHERE t.importe >:pImporte")
//    Page<TransaccionDto> listarTransaccionePaginadas(
//            @Param("pImporte") BigDecimal pImporte,
//            Pageable pageable);
//
//


}
