package marilane.gesprod.produit.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import marilane.gesprod.categorie.entity.Category;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "produits")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "category")
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true, length = 48)
    @NotBlank(message = "{Size.produit.nomProduit}")
    @Size(min = 3, max = 48, message = "{Size.produit.nomProduit}")
    private String nomProduit;

    @Column(nullable = false)
    @Min(value = 25, message = "{Min.produit.prixProduit}")
    @Max(value = 500000, message = "{Max.produit.prixProduit}")
    private Integer prixProduit;

    @Column(nullable = false)
    @FutureOrPresent(message = "{FutureOrPresent.produit.dateExpiration}")
    private LocalDate dateExpiration;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;
}