package com.oussama.commandesms.web;

import com.oussama.commandesms.modele.Produit;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(name="PRODUIT-MS")
public interface ProduitFeign {
    @GetMapping("/produits/{id}")
    public Produit getProduitById(@PathVariable Long id);

}