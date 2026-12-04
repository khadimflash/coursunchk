package sn.unchk.coursunchk.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/** Une ligne de commande envoyée par le client : un produit et une quantité (jamais de prix). */
public record OrderLineDTO(

        @NotNull(message = "Le produit est obligatoire")
        Long productId,

        @Min(value = 1, message = "La quantité doit être d'au moins 1")
        int quantity
) { }
