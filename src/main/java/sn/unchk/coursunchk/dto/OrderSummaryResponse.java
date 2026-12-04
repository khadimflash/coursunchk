package sn.unchk.coursunchk.dto;

import sn.unchk.coursunchk.entity.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/** Version allégée d'une commande (sans les lignes), utilisée dans les listes. */
public record OrderSummaryResponse(
        Long id,
        LocalDateTime orderDate,
        OrderStatus status,
        BigDecimal totalPrice,
        Long clientId
) { }
