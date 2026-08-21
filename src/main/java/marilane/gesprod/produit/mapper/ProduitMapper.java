package marilane.gesprod.produit.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import marilane.gesprod.produit.dto.CreateProduitRequest;
import marilane.gesprod.produit.dto.ProduitResponse;
import marilane.gesprod.produit.dto.UpdateProduitRequest;
import marilane.gesprod.produit.entity.Produit;

@Mapper( componentModel = MappingConstants.ComponentModel.SPRING)

public interface ProduitMapper {
    @Mapping( target = "id", ignore = true)
    @Mapping( target = "category", ignore = true)
    Produit toEntity(CreateProduitRequest request);

    @Mapping( target = "categoryId" , source = "category.id")
    @Mapping( target = "categoryNom" , source ="category.nomCategory")
    @Mapping( target = "isPerime" , expression = "java(produit.getDateExpiration().isBefore(java.time.LocalDate.now()))")
    ProduitResponse toResponse(Produit produit);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping( target = "id" , ignore = true)
    @Mapping( target = "category" , ignore = true)
    void updateEntityFromDto(UpdateProduitRequest request, @MappingTarget Produit produit);
}


