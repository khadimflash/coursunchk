package sn.unchk.coursunchk.dto;

import jakarta.validation.constraints.NotNull;
import sn.unchk.coursunchk.entity.OrderStatus;

public record UpdateOrderStatusDTO(

        @NotNull(message = "Le statut est obligatoire")
        OrderStatus status
) { }
