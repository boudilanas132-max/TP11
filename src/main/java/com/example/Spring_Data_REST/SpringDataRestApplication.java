package com.example.Spring_Data_REST;

import com.example.Spring_Data_REST.Compte;
import com.example.Spring_Data_REST.CompteRepository;
import com.example.Spring_Data_REST.TypeCompte;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringDataRestApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringDataRestApplication.class, args);
	}
    @Bean
    CommandLineRunner start(CompteRepository compteRepository,
                            ClientRepository clientRepository,
                            RepositoryRestConfiguration restConfiguration) {
        return args -> {
            restConfiguration.exposeIdsFor(Compte.class, Client.class);

            Client c1 = clientRepository.save(new Client(null, "Amal", "amal@gmail.com", null));
            Client c2 = clientRepository.save(new Client(null, "Ali", "ali@gmail.com", null));

            compteRepository.save(new Compte(null, Math.random() * 9000, LocalDate.now(), TypeCompte.EPARGNE, c1));
            compteRepository.save(new Compte(null, Math.random() * 9000, LocalDate.now(), TypeCompte.COURANT, c1));
            compteRepository.save(new Compte(null, Math.random() * 9000, LocalDate.now(), TypeCompte.EPARGNE, c2));

            compteRepository.findAll().forEach(System.out::println);
        };
    }
	}
