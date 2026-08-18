package marilane.gesprod.produit.dto;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public record CreateProduitRequest(

    @Size( min = 3 , max = 48 , message = "{Size.produit.nomProduit}")
    String nomProduit,

    
    @Min(value=25,message="{Min.produit.prixProduit}")
    @Max(value=500000,message="{Max.produit.prixProduit}")
    Integer prixProduit,

   
    @FutureOrPresent(message = "{FutureOrPresent.produit.dateProduit}")
    LocalDate dateExpiration,

    UUID categoryId


){}
