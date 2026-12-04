package sn.unchk.coursunchk.mapper;

import sn.unchk.coursunchk.dto.OrderLineResponse;
import sn.unchk.coursunchk.dto.OrderResponse;
import sn.unchk.coursunchk.dto.OrderSummaryResponse;
import sn.unchk.coursunchk.entity.Order;
import sn.unchk.coursunchk.entity.OrderDetails;

public final class OrderMapper {
    private OrderMapper() { }

    public static OrderResponse toResponse(Order order) {
        return new OrderResponse(order.getId(), order.getOrderDate(), order.getStatus(), order.getTotalPrice(),
                order.getClient().getId(),
                order.getOrderDetails().stream().map(OrderMapper::toLineResponse).toList());
    }

    public static OrderSummaryResponse toSummary(Order order) {
        return new OrderSummaryResponse(order.getId(), order.getOrderDate(), order.getStatus(),
                order.getTotalPrice(), order.getClient().getId());
    }

    private static OrderLineResponse toLineResponse(OrderDetails d) {
        return new OrderLineResponse(d.getProduct().getId(), d.getProduct().getName(),
                d.getUnitPrice(), d.getQuantity(), d.getLineTotal());
    }
}
