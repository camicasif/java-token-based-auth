package com.bnb;

import com.bnb.bl.Banco;
import com.bnb.repository.UserRepository;
import com.bnb.repository.bl.BancoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jasypt.encryption.pbe.PooledPBEStringEncryptor;
import org.jasypt.encryption.pbe.config.SimpleStringPBEConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class Inicializer implements CommandLineRunner {
    private final UserRepository userRepository;
    private final BancoRepository bancoRepository;

    private final PasswordEncoder passwordEncoder;


    @Override
    public void run(String... args) throws Exception {
        if (this.userRepository.findAll().isEmpty()){
            UserEntity userEntity = new UserEntity();
            userEntity.setName("Cami");
            userEntity.setEstado(UserStatus.ACTIVO);
            userEntity.setPassword(this.passwordEncoder.encode("123"));
            userEntity.setEmail("camila@gmail.com");
            userEntity.setFirstName("Vargas");
            userEntity.setSecondName("Flores");
            userEntity.setAddress("Pasillo Tarija #77");
            userEntity.setPhone("67709167");
            this.userRepository.save(userEntity);

        }
        if (this.bancoRepository.findAll().isEmpty()){
            List<String> nombresBancos = Arrays.asList(
                    "Bank of America", "JPMorgan Chase", "Citigroup", "Wells Fargo",
                    "Goldman Sachs", "Morgan Stanley", "HSBC", "Barclays",
                    "Deutsche Bank", "BNP Paribas", "Credit Suisse", "UBS",
                    "Santander", "BBVA", "ING Group", "Rabobank",
                    "UniCredit", "Lloyds Banking Group", "Royal Bank of Canada", "Scotiabank"
            );

            for (String nombre : nombresBancos) {
                Banco banco = Banco.builder()
                        .nombre(nombre)
                        .descripcion("Descripción del " + nombre)
                        .build();
                this.bancoRepository.save(banco);
            }

        }
    }
}
