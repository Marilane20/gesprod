package marilane.gesprod.produit.entity;
import java.time.LocalDate;
import java.util.UUID;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import marilane.gesprod.categorie.entity.Category;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "produits")
@ToString( exclude = "category")


public class Produit {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @Column(nullable = false , unique = true )
    @Size( min = 3 , max = 48 , message = "{Size.produit.nomProduit}")
    private String nomProduit;

    
   @Column(nullable=false)
   @Min(value=25,message="{Min.produit.prixProduit}")
   @Max(value=500000,message="{Max.produit.prixProduit}")
   private int prixProduit;

    @Column(nullable = false)
    @FutureOrPresent(message = "{FutureOrPresent.produit.dateProduit}")
    private LocalDate dateExpiration;

    @ManyToOne
    @JoinColumn( name = "category_id" , nullable = false)
    @JsonIgnoreProperties("produits")
    private Category category;

}
