package com.proyecto.paitoEventos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class PaitoEventosApplication {

	public static void main(String[] args) {
		SpringApplication.run(PaitoEventosApplication.class, args);
	}

}
