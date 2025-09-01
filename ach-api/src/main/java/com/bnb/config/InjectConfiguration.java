package com.bnb.config;


import com.bnb.repository.bl.TransaccionRepository;
import com.bnb.services.bl.TransaccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.client.RestTemplate;

@Configuration
public class InjectConfiguration {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

//    @Scheduled(fixedRate = 10000,zone = "America/La_Paz")
//    public void schedule(){
//        System.out.println("10 segundos");
//    }

//    @Scheduled(cron = "0 0 23 * * ?")
//    public void schedule(){
//        System.out.println("scheduled");
//    }




}
