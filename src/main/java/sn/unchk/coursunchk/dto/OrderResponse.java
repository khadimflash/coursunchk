package sn.unchk.coursunchk.dto;

import sn.unchk.coursunchk.entity.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/** Détail complet d'une commande, avec ses lignes. */
public record OrderResponse(
        Long id,
        LocalDateTime orderDate,
        OrderStatus status,
        BigDecimal totalPrice,
        Long clientId,
        List<OrderLineResponse> lines
) { }
