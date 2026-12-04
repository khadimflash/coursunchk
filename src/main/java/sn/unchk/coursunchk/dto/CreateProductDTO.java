package sn.unchk.coursunchk.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record CreateProductDTO(

        @NotBlank(message = "Le nom est obligatoire")
        @Size(max = 150, message = "Le nom ne doit pas dépasser 150 caractères")
        String name,

        @Size(max = 500, message = "La description ne doit pas dépasser 500 caractères")
        String description,

        @NotNull(message = "Le prix est obligatoire")
        @DecimalMin(value = "0.00", inclusive = false, message = "Le prix doit être supérieur à 0")
        @Digits(integer = 10, fraction = 2, message = "Prix invalide (10 chiffres max, 2 décimales)")
        BigDecimal price,

        @Size(max = 100, message = "La catégorie ne doit pas dépasser 100 caractères")
        String category
) { }
