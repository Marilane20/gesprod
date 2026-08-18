package marilane.gesprod.produit.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import marilane.gesprod.produit.entity.Produit;

public interface ProduitRepository  extends JpaRepository<Produit, UUID> {

    boolean existsByNomProduitIgnoreCase(String nomProduit);
    List<Produit> findByCategoryId(UUID categoryId);
    
    

}
