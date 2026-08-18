package marilane.gesprod.produit.dto;

import java.time.LocalDate;
import java.util.UUID;

public  record ProduitResponse (

    String nomProduit,
    int prixProduit,
    LocalDate dateExpiration,
    boolean isPerime,
    UUID categoryId,
    String categoryNom


    
)
{}
