package com.example.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entities.Cliente;
import com.example.demo.repository.ClientRepository;

@Service
public class ClientService {

	@Autowired     // INYECTA EL REPOSITORIO DE CLIENTE AUTOMATICAMENTE
	private ClientRepository clientRepository;

	
	
	
    public List<Cliente> findAll() {
        return clientRepository.findAll();
    }

 
    public Optional<Cliente> findById(String cif) {
        return clientRepository.findById(cif);
    }

    public Cliente saveClient(Cliente cliente) {
        return clientRepository.save(cliente);
    }

   
    public void deleteClient(String cif) {
    	clientRepository.deleteById(cif);
    }
}
