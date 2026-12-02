package com.oussama.commandesms.modele;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class Produit {
    private Long  id;
    private String intitule;
    private Double prix;
    private Integer stock;
}