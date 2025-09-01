package com.bnb.config;


import com.bnb.services.bl.TransaccionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.client.RestTemplate;
@Slf4j
@Configuration
public class JobConfiguration {

    @Autowired
    private TransaccionService transaccionService;

//    @Scheduled(fixedRate = 10000,zone = "America/La_Paz")
//    public void schedule(){
//        System.out.println("10 segundos");
//    }

//    @Scheduled(cron = "0 0 23 * * ?")
//    public void schedule(){
//        System.out.println("scheduled");
//    }

//    @Scheduled(fixedRate = 5000, zone = "America/La_Paz")
//    public void schedule() {
//        log.info("Ejecutando la tarea programada: " + java.time.LocalDateTime.now());
//        this.transaccionService.getBancos();
//    }


}
