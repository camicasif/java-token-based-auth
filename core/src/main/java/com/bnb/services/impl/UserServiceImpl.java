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
import com.bnb.util.StringUtils;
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
import java.util.regex.Pattern;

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

    @Transactional
    @Override
    public UserRespDto save(UserRequestDto dto) {
        validateUserRequestDto(dto);

        UserEntity userEntity = mapDtoToEntity(dto);

        UserEntity newUser = userRepository.save(userEntity);
        log.info("Nuevo usuario creado: {}", newUser);

        return new UserRespDto(
                newUser.getName(),
                newUser.getEmail(),
                newUser.getPhone(),
                newUser.getAddress()
        );
    }

    private void validateUserRequestDto(UserRequestDto dto) {
        if (dto == null) {
            log.error("El DTO de solicitud de usuario es nulo");
            throw new BadRequestException("El DTO de solicitud de usuario no puede ser nulo");
        }

        if (!StringUtils.hasText(dto.getName())) {
            log.error("El nombre no puede ser nulo o vacío");
            throw new BadRequestException("El nombre no puede ser nulo o vacío");
        }
        if (!StringUtils.hasText(dto.getFirstName())) {
            log.error("El apellido paterno no puede ser nulo o vacío");
            throw new BadRequestException("El apellido paterno no puede ser nulo o vacío");
        }
        if (!StringUtils.hasText(dto.getSecondName())) {
            log.error("El apellido materno no puede ser nulo o vacío");
            throw new BadRequestException("El apellido materno no puede ser nulo o vacío");
        }
        if (!StringUtils.hasText(dto.getEmail())) {
            log.error("El correo electrónico no puede ser nulo o vacío");
            throw new BadRequestException("El correo electrónico no puede ser nulo o vacío");
        }
        if (!isValidEmail(dto.getEmail())) {
            log.error("El correo electrónico {} no tiene un formato válido", dto.getEmail());
            throw new BadRequestException("El correo electrónico no tiene un formato válido");
        }

        if (userRepository.existsByEmail(StringUtils.trimToEmpty(dto.getEmail()))) {
            log.error("El correo electrónico {} ya está en uso", dto.getEmail());
            throw new BadRequestException("El correo electrónico ya está en uso");
        }
    }

    private boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        Pattern pattern = Pattern.compile(emailRegex);
        return pattern.matcher(email).matches();
    }

    private UserEntity mapDtoToEntity(UserRequestDto dto) {
        UserEntity userEntity = new UserEntity();
        userEntity.setName(StringUtils.trimToEmpty(dto.getName()));
        userEntity.setFirstName(StringUtils.trimToEmpty(dto.getFirstName()));
        userEntity.setSecondName(StringUtils.trimToEmpty(dto.getSecondName()));
        userEntity.setEmail(StringUtils.trimToEmpty(dto.getEmail()));
        userEntity.setPassword(this.passwordEncoder.encode(StringUtils.trimToEmpty(dto.getPassword())));
        userEntity.setAddress(StringUtils.trimToEmpty(dto.getAddress()));
        userEntity.setPhone(StringUtils.trimToEmpty(dto.getPhone()));
        userEntity.setEstado(dto.getStatus());
        userEntity.setCi(dto.getCi());

        return userEntity;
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
        if (userAuth.getUsername().isEmpty() || userAuth.getPassword().isEmpty()) {
            throw new BadRequestException("Datos vacíos");
        }

        Optional<UserEntity> userOpt = userRepository.findByEmail(userAuth.getUsername());

        UserEntity user = userOpt.orElseThrow(() -> {
            log.error("El email no existe: "+userAuth.getUsername());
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
