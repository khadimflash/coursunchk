package sn.unchk.coursunchk.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CreateClientDTO(

        @NotBlank(message = "Le prénom est obligatoire")
        String firstName,

        @NotBlank(message = "Le nom est obligatoire")
        String lastName,

        @NotBlank(message = "L'email est obligatoire")
        @Email(message = "Format email invalid")
        String email,

        @Pattern(regexp = "^\\+?[0-9]{9,15}$", message = "Numéro de téléphone invalide")
        String phoneNumber
) {}
