package com.oussama.clientsms.WEB;

import com.oussama.clientsms.Repository.ClientRepository;
import com.oussama.clientsms.entite.Client;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController @RequestMapping("/clients")

public class ClientController {
    public ClientController(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    private final ClientRepository clientRepository;

    @GetMapping
    public List<Client> findAll() {
        return clientRepository.findAll();
    }
    @GetMapping("/{id}")
    public Client findById(@PathVariable Long id) {
        return clientRepository.findById(id).get();
    }

}
