package com.example.pcmarket.payload;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CategoryDTO {
    private String id;

 //   @NotBlank(message = "NameUz required")
    private String nameUz;

 //   @NotBlank(message = "NameRu required")
    private String nameRu;

  //  @NotBlank(message = "NameEn required")
    private String nameEn;

 //   @NotBlank(message = "CategoryKey required")
    private String categoryKey;
}
