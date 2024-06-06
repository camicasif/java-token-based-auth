package com.bnb.services.impl;
import com.bnb.UserEntity;
import com.bnb.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Slf4j
@Service
@RequiredArgsConstructor

public class UserDetailsServiceImpl implements org.springframework.security.core.userdetails.UserDetailsService {

    private final UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity authUser = this.userRepository.findByEmail(username.toLowerCase())
                .orElseThrow(()->new UsernameNotFoundException("No existe el usuario"));

        return new User(
                authUser.getUsername(),
                authUser.getPassword(),
                authUser.isEnabled(),
                true,
                authUser.isCredentialsNonExpired(),
                true,
                authUser.getAuthorities()
        );
    }
}
