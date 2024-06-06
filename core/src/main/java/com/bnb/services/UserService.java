package com.bnb.services;


import com.bnb.UserEntity;
import com.bnb.dto.UserAuthenticationRequestDto;
import com.bnb.dto.UserAuthenticationResponseDto;
import com.bnb.dto.UserRequestDto;
import com.bnb.dto.UserRespDto;

import java.util.List;
import java.util.Optional;

public interface UserService {

    UserRespDto save(UserRequestDto dto);
    List<UserRespDto> list();
    List<UserRespDto> list2();
    UserRespDto createUser(UserRequestDto user) throws Exception;
    UserRespDto updateUserByToken(String token) throws Exception;
    UserRespDto updateUser(UserRequestDto userRequestDto) throws Exception;
    UserAuthenticationResponseDto authenticate(UserAuthenticationRequestDto userAuth);
    Optional<UserEntity> findUserByEmail(String userAuth);


}
