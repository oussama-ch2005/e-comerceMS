package com.oussama.clientsms.Repository;

import com.oussama.clientsms.entite.Client;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ClientRepository  extends JpaRepository<Client,Long> {
}
