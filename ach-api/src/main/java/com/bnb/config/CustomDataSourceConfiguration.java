package com.bnb.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@Slf4j
@PropertySource("classpath:application.yml")
public class CustomDataSourceConfiguration {

    @Autowired
    private PasswordEncoder passwordEncoder;
    @Value("${spring.datasource.url}")
    private String dbUrl;

    @Value("${spring.datasource.username}")
    private String username;

    @Value("${spring.datasource.password}")
    private String password;

//    @Bean
//    @Primary
//    public DataSource dataSource() {
//        // Intercepte y modifique las variables de entorno aquí
//        String decryptedPassword = decryptPassword(password);
//
//        // Cree la instancia de DataSource usando los valores modificados
//        return new DriverManagerDataSource(dbUrl, username, decryptedPassword);
//    }
//
//    private String decryptPassword(String textPlain) {
//        // Implemente la lógica de descifrado aquí
//
//        // Encripte la contrasena
//        String encryptedPassword = passwordEncoder.encode(textPlain);
//        log.error(String.valueOf(passwordEncoder.matches(textPlain,encryptedPassword)));
//
//        return "$2a$10$Ywoyz7L.WcjCC8/yzccNxeHWuFw6AIxVxQOl8/RICwdgOAR/WbEkW"; // Reemplace con la lógica real
//    }
}
