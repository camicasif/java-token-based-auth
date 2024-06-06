package com.bnb.services.impl;

import com.bnb.UserEntity;
import com.bnb.dto.UserAuthenticationRequestDto;
import com.bnb.dto.UserAuthenticationResponseDto;
import com.bnb.dto.UserRequestDto;
import com.bnb.dto.UserRespDto;
import com.bnb.exceptions.BadRequestException;
import com.bnb.exceptions.UnauthorizedException;
import com.bnb.repository.UserRepository;
import com.bnb.services.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
@Slf4j
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
//    private final JwtTokenProvider jwtTokenProvider;
//    private final AuthenticationManager authenticationManager;
//
//    public UserServiceImpl(JwtTokenProvider jwtTokenProvider, AuthenticationManager authenticationManager) {
//        this.jwtTokenProvider = jwtTokenProvider;
//        this.authenticationManager = authenticationManager;
//    }

//    public AuthController(AuthenticationManager authenticationManager,
//                          JwtTokenProvider jwtTokenProvider,
//                          UserService userService) {
//        this.authenticationManager = authenticationManager;
//        this.jwtTokenProvider = jwtTokenProvider;
//        this.userService = userService;
//    }

    @Override
    public UserRespDto save(UserRequestDto dto) {
        log.warn("antes de entrar al metodo");
        UserEntity userEntity = new UserEntity();
        userEntity.setName(dto.getName());
        userEntity.setFirstName(dto.getFirstName());
        userEntity.setSecondName(dto.getSecondName());
        userEntity.setEmail(dto.getEmail());
        userEntity.setPassword(this.passwordEncoder.encode(dto.getPassword()));
        userEntity.setAddress(dto.getAddress());
        userEntity.setPhone(dto.getPhone());
        userEntity.setEstado(dto.getStatus());

        try {
            UserEntity newUser = userRepository.save(userEntity);
            log.info("newUse: ", newUser);

            return new UserRespDto( newUser.getName(), newUser.getEmail(),
                    newUser.getPhone(), newUser.getAddress());
        }
        catch (Exception e){
            log.error(e.getMessage());
        }
        return null;
    }

    @Override
    @Transactional(readOnly=true)
    public List<UserRespDto> list() {
        return userRepository.listar();
    }

    @Override
    @Transactional(readOnly=true)
    public List<UserRespDto> list2() {
        return userRepository.listar2();
    }

    @Override
    public UserRespDto createUser(UserRequestDto user) throws Exception {
        Optional<UserEntity> existingUser = userRepository.findByNameAndFirstName(user.getName(),
                user.getFirstName());
        if (existingUser.isPresent()) {
            throw new BadRequestException("User with the same first name and last name already exists");
        }
        if (user.getName().length()>60||user.getFirstName().length()>60||user.getSecondName().length()>60){
            throw new UnauthorizedException("Demasiados caracteres");

        }
        return save(user);
    }

    @Override
    public UserRespDto updateUserByToken(String  token) throws Exception {
      return null;
    }

    @Override
    public UserRespDto updateUser(UserRequestDto userDto ) throws Exception {
        Optional<UserEntity> userOpt = userRepository.findByEmail(userDto.getEmail());
        if (userOpt.isEmpty()) throw new BadRequestException("User inexistente");
        UserEntity userEntity = userOpt.get();
        userEntity.setEmail(userDto.getEmail());
        userEntity.setPhone(userDto.getPhone());
        userEntity.setAddress(userDto.getAddress());

        try {
            UserEntity updatedUser = userRepository.save(userEntity);
            return new UserRespDto( updatedUser.getName(),
                    updatedUser.getEmail(), updatedUser.getPhone(),updatedUser.getAddress());
        } catch (Exception e) {
            log.error("Error updating user: " + e.getMessage());
            throw new Exception("Error updating user");
        }
    }

    @Override
    public UserAuthenticationResponseDto authenticate(UserAuthenticationRequestDto userAuth) {
        if (userAuth.getEmail().isEmpty() || userAuth.getPassword().isEmpty()) {
            throw new BadRequestException("Datos vacíos");
        }

        Optional<UserEntity> userOpt = userRepository.findByEmail(userAuth.getEmail());

        UserEntity user = userOpt.orElseThrow(() -> {
            log.error("El email no existe: "+userAuth.getEmail());
            return new UnauthorizedException("Credenciales inválidas");
        });

//        try {
//            Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(data.getUsername(), data.getPassword()));
//            SecurityContextHolder.getContext().setAuthentication(authentication);
//            return jwtTokenProvider.createToken(data.getUsername());
//        } catch (AuthenticationException e) {
//            log.error("Error al verificar las credenciales", e);
//            throw new BadCredentialsException("Las credenciales son incorrectas");
//        } catch (Exception e) {
//            log.error("Error de autentificacion: ", e);
//            throw e;
//        }
//        try {
//            authenticationManager.authenticate(
//                    new UsernamePasswordAuthenticationToken(
//                            request.getEmail(),
//                            request.getPassword()
//                    )
//            );
//        } catch (AuthenticationException ex) {
//            throw new UnauthorizedException("Credenciales inválidas");
//        }
//
//        revokeAllUserTokens(user);
//        String jwtToken = jwtService.generateToken(user);
//        String refreshToken = jwtService.generateRefreshToken(user);
//        saveUserToken(user, jwtToken);
//        return AuthenticationResponse.builder()
//                .accessToken(jwtToken)
//                .refreshToken(refreshToken)
//                .build();

        return new UserAuthenticationResponseDto("cami","insert token here");
    }

    @Override
    public Optional<UserEntity> findUserByEmail(String userAuth) {
        Optional<UserEntity> userOpt = userRepository.findByEmail(userAuth);

        return userOpt;
    }
}
