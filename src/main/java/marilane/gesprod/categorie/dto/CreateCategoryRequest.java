package marilane.gesprod.categorie.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateCategoryRequest(

    @NotBlank(message = "{Size.category.nomCategory}")
    @Size(min = 3, max = 48, message = "{Size.category.nomCategory}")
    String nomCategory
) {

}
