package com.java360.pmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
	Anotação que indica para o Srping Boot
	que esse é o ponto de entrada da Aplicação.
*/

@SpringBootApplication
public class PManagerApplication {

	public static void main(String[] args) {
		SpringApplication.run(PManagerApplication.class, args);
	}

}
