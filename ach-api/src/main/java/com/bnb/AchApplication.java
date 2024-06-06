package com.bnb;

import com.ulisesbocchio.jasyptspringboot.annotation.EnableEncryptableProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableEncryptableProperties
@EntityScan("com.bnb")
@EnableJpaRepositories(basePackages = {"com.bnb"})
public class AchApplication {

	public static void main(String[] args) {
		SpringApplication.run(AchApplication.class, args);
	}

}
