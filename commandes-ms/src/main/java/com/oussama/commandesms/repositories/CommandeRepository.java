package com.oussama.commandesms.repositories;

import com.oussama.commandesms.Entite.Commande;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommandeRepository extends JpaRepository<Commande, Long> {
}
