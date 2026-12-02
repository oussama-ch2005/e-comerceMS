package com.oussama.commandesms.web;

import com.oussama.commandesms.modele.Client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="CLIENTS-MS")
public interface ClientFeign {
    @GetMapping("/clients/{id}")
    public Client getClientById(@PathVariable Long id);

}