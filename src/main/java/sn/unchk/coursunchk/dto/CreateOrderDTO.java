package sn.unchk.coursunchk.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record CreateOrderDTO(

        @NotNull(message = "Le client est obligatoire")
        Long clientId,

        @NotEmpty(message = "La commande doit contenir au moins une ligne")
        List<@Valid OrderLineDTO> lines
) { }
