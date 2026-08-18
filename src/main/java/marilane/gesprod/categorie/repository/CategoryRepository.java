package marilane.gesprod.categorie.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import marilane.gesprod.categorie.entity.Category;

public interface CategoryRepository extends  JpaRepository<Category,UUID> {

     boolean existsByNomCategoryIgnoreCase(String nomCategory);

}
