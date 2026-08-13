package marilane.gesprod.produits;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepository  extends JpaRepository<Produit, UUID> {

    boolean existsByNomProduitIgnoreCase(String nomProduit);
    List<Produit> findByCategoryId(UUID categoryId);
    
    

}
