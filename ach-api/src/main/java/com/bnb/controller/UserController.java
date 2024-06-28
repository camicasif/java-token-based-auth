package com.bnb.controller;

import com.bnb.UserEntity;
import com.bnb.config.JwtTokenProvider;
import com.bnb.dto.UserAuthenticationRequestDto;
import com.bnb.dto.UserAuthenticationResponseDto;
import com.bnb.dto.UserRequestDto;
import com.bnb.dto.UserRespDto;
import com.bnb.services.UserService;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;
import java.util.Optional;

@Slf4j
@RestController()
@RequestMapping("/api/v1/authUser")
public class UserController {

    @Autowired
    private UserService userService;
    private  final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;

    public UserController(AuthenticationManager authenticationManager, JwtTokenProvider jwtTokenProvider) {
        this.authenticationManager = authenticationManager;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @GetMapping
    public ResponseEntity<List<UserRespDto>> getAllUsers(){
        return ResponseEntity.ok(userService.list());
    }

    @PostMapping("/register")
    public ResponseEntity<UserRespDto> saveUser(@RequestBody UserRequestDto user) throws Exception {
            return ResponseEntity.ok(userService.createUser(user));
    }

    @PostMapping("/login")
    public ResponseEntity<UserAuthenticationResponseDto> authenticate(@RequestBody UserAuthenticationRequestDto userAuth) throws Exception {
        return ResponseEntity.ok(validateAuthData(userAuth));
    }

    private UserAuthenticationResponseDto validateAuthData(UserAuthenticationRequestDto data) {
        String username = data.getUsername();
        UserEntity authAuthUser;
        try {
            Optional<UserEntity> userOpt = userService.findUserByEmail(data.getUsername());
            if (userOpt.isEmpty()) {
                throw new BadCredentialsException("Username " + username + "no encontrado.");
            }
        } catch (Exception e) {
            log.error("No se encontró el usuario " + username + " Registrado en la base de datos");
            throw e;
        }

        try {
            Authentication authentication =
                    authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(data.getUsername(), data.getPassword()));
            SecurityContextHolder.getContext().setAuthentication(authentication);
            return UserAuthenticationResponseDto.builder().token(jwtTokenProvider.createToken(data.getUsername())).username(data.getUsername()).build();
        } catch (Exception e) {
            log.error("Error de autentificacion: ", e);
            throw e;
        }
    }
//    @PutMapping
//    public ResponseEntity<UserRespDto> updateUser(@RequestHeader("Authorization") String token) throws Exception {
//        return ResponseEntity.ok(userService.updateUserByToken(token));
//    }

    @PutMapping
    public ResponseEntity<UserRespDto> updateUserById(@RequestBody UserRequestDto userDto) throws Exception {
        return ResponseEntity.ok(userService.updateUser(userDto));
    }

//    @GetMapping()
//    public ResponseEntity<List<UserRespDto>> getAllUsers2(){
//        return ResponseEntity.ok(userService.list2());
//    }


}
