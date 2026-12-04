package sn.unchk.coursunchk.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import sn.unchk.coursunchk.dto.CreateOrderDTO;
import sn.unchk.coursunchk.dto.OrderResponse;
import sn.unchk.coursunchk.dto.OrderSummaryResponse;
import sn.unchk.coursunchk.dto.UpdateOrderStatusDTO;
import sn.unchk.coursunchk.services.OrderService;

import java.net.URI;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    // POST http://localhost:8080/api/v1/orders
    @PostMapping("/orders")
    public ResponseEntity<OrderResponse> create(@Valid @RequestBody CreateOrderDTO dto) {
        OrderResponse created = orderService.create(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(created.id()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    // GET http://localhost:8080/api/v1/orders?page=0&size=20&sort=orderDate,desc
    @GetMapping("/orders")
    public PagedModel<OrderSummaryResponse> getAll(
            @PageableDefault(size = 20, sort = "orderDate", direction = org.springframework.data.domain.Sort.Direction.DESC)
            Pageable pageable) {
        return new PagedModel<>(orderService.getAll(pageable));
    }

    // GET http://localhost:8080/api/v1/orders/{id}
    @GetMapping("/orders/{id}")
    public OrderResponse getById(@PathVariable Long id) {
        return orderService.getById(id);
    }

    // GET http://localhost:8080/api/v1/clients/{clientId}/orders
    @GetMapping("/clients/{clientId}/orders")
    public PagedModel<OrderSummaryResponse> getByClient(
            @PathVariable Long clientId,
            @PageableDefault(size = 20, sort = "orderDate", direction = org.springframework.data.domain.Sort.Direction.DESC)
            Pageable pageable) {
        return new PagedModel<>(orderService.getByClient(clientId, pageable));
    }

    // PATCH http://localhost:8080/api/v1/orders/{id}/status
    @PatchMapping("/orders/{id}/status")
    public OrderResponse updateStatus(@PathVariable Long id, @Valid @RequestBody UpdateOrderStatusDTO dto) {
        return orderService.updateStatus(id, dto.status());
    }
}
