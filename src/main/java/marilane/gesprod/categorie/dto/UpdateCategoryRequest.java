package marilane.gesprod.categorie.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateCategoryRequest(
    @NotBlank(message = "{Size.category.nomCategory}")
    @Size
    String nomCategory
){}
