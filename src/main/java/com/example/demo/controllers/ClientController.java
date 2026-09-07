package com.example.demo.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.Cliente;
import com.example.demo.services.ClientService;

@RestController
@RequestMapping("/api/clientes")
public class ClientController {

	
	@Autowired
    private ClientService clientService;

    // Escucha peticiones GET en: http://localhost:8080/api/clientes
    @GetMapping
    public List<Cliente> listarTodos() {
        // El controlador simplemente delega el trabajo al servicio
        return clientService.findAll(); 
    }

    // Escucha peticiones GET en: http://localhost:8080/api/clientes/{cif} (ej: /api/proyectos/A221)
    @GetMapping("/{cif}")
    public ResponseEntity<Cliente> obtenerPorId(@PathVariable String cif) {
        return clientService.findById(cif)
                .map(cliente -> ResponseEntity.ok().body(cliente)) // Si existe, devuelve 200 OK con los datos
                .orElse(ResponseEntity.notFound().build());          // Si no, devuelve 404 Not Found
    }
    
    // ESCUCHA PETICIONES POSTMAN EN : http://localhost:8080/api/clientes/nuevo
   
    @PostMapping("/new")
    public ResponseEntity<Cliente> newClient (@RequestBody Cliente nuevoCliente) { // @RequestBody. Esto significa que está esperando obligatoriamente recibir un paquete de datos con la información del cliente para poder guardarlo
    	
    	Cliente clienteGuardado = clientService.saveClient(nuevoCliente);
    	return ResponseEntity.ok().body(clienteGuardado);
    	
    }
    
    @DeleteMapping("/delete")
    public ResponseEntity<Cliente> deleteClient (@PathVariable String cif) {
    	
    	if (clientService.findById(cif).isPresent()) {
    		
    		clientService.deleteClient(cif);
    		
    		return ResponseEntity.noContent().build();
    	} else {
    		
    		return ResponseEntity.noContent().build();
    	}
    
    }
    
    
}
