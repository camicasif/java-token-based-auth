package com.bnb.repository;

import com.bnb.UserEntity;
import com.bnb.dto.UserRespDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, UUID> {


    @Query("SELECT new com.bnb.dto.UserRespDto(u.name,u.email) "
            + "from UserEntity u")
    List<UserRespDto> listar();

    @Query("SELECT u from UserEntity u")
    List<UserRespDto> listar2();

    Optional<UserEntity> findByNameAndFirstName(String name, String firstName);
    Optional<UserEntity> findByEmail(String email);
    boolean existsByEmail(String email);









}
