package com.oussama.produitsms.Web;

import com.oussama.produitsms.Entite.Produit;
import com.oussama.produitsms.Repository.ProduitRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController

@RequestMapping("/produits")

public class ProduitController {
    public ProduitController(ProduitRepository produitRepository) {
        this.produitRepository = produitRepository;
    }

    ProduitRepository      produitRepository;

    @GetMapping
    public List<Produit> findAll() {
        return produitRepository.findAll();
    }

    @GetMapping("/{id}")
    public Produit findById(@PathVariable Long id) {
        return produitRepository.findById(id).get();
    }


}
