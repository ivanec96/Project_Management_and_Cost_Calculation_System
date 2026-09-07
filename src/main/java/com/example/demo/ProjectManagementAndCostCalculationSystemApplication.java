package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.repository.ClientRepository;

@SpringBootApplication
public class ProjectManagementAndCostCalculationSystemApplication implements CommandLineRunner {

	@Autowired
	private ClientRepository clientRepository;
	
	public static void main(String[] args) {
		SpringApplication.run(ProjectManagementAndCostCalculationSystemApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
	
		System.out.println("--- PRUEBA DE CONEXIÓN A LA BASE DE DATOS ---");
		
		clientRepository.findAll().forEach(cliente -> System.out.println(cliente.toString()));
	}

}
