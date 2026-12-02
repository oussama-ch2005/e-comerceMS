package com.oussama.produitsms.Repository;

import com.oussama.produitsms.Entite.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepository extends JpaRepository<Produit,Long> {
}
