package com.oussama.produitsms;

import com.oussama.produitsms.Entite.Produit;
import com.oussama.produitsms.Repository.ProduitRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProduitsMsApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProduitsMsApplication.class, args);
    }

    @Bean
    CommandLineRunner init(ProduitRepository repository) {
        return args -> {
            Produit p1 = Produit.builder()
                    .intitule("PC DELL")
                    .prix(7000.00)
                    .stock(10)
                    .build();
            repository.save(p1);

            Produit p2 = Produit.builder()
                    .intitule("PC HP")
                    .prix(9000.00)
                    .stock(5)
                    .build();
            repository.save(p2);



        };
    }

}
