package marilane.gesprod.categorie.mapper;


import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import marilane.gesprod.categorie.dto.CategoryResponse;
import marilane.gesprod.categorie.dto.CreateCategoryRequest;
import marilane.gesprod.categorie.dto.UpdateCategoryRequest;
import marilane.gesprod.categorie.entity.Category;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CategoryMapper {

    Category toEntity(CreateCategoryRequest request);
    CategoryResponse toResponse(Category category);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "produits", ignore = true)
    void updateEntityFromDto(UpdateCategoryRequest request, @MappingTarget Category category);


}
