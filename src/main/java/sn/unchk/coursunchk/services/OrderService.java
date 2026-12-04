package sn.unchk.coursunchk.services;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.unchk.coursunchk.dto.CreateOrderDTO;
import sn.unchk.coursunchk.dto.OrderResponse;
import sn.unchk.coursunchk.dto.OrderSummaryResponse;
import sn.unchk.coursunchk.entity.Client;
import sn.unchk.coursunchk.entity.Order;
import sn.unchk.coursunchk.entity.OrderDetails;
import sn.unchk.coursunchk.entity.OrderStatus;
import sn.unchk.coursunchk.entity.Product;
import sn.unchk.coursunchk.exception.ConflictException;
import sn.unchk.coursunchk.exception.NotFoundException;
import sn.unchk.coursunchk.mapper.OrderMapper;
import sn.unchk.coursunchk.repository.ClientRepository;
import sn.unchk.coursunchk.repository.OrderRepository;
import sn.unchk.coursunchk.repository.ProductRepository;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OrderService {
    private final OrderRepository orderRepository;
    private final ClientRepository clientRepository;
    private final ProductRepository productRepository;

    @Transactional
    public OrderResponse create(CreateOrderDTO dto) {
        Client client = clientRepository.findById(dto.clientId())
                .orElseThrow(() -> new NotFoundException("Client introuvable : " + dto.clientId()));

        // si un même produit apparaît plusieurs fois, on additionne les quantités
        Map<Long, Integer> quantities = new LinkedHashMap<>();
        dto.lines().forEach(line -> quantities.merge(line.productId(), line.quantity(), Integer::sum));

        Map<Long, Product> products = productRepository.findAllById(quantities.keySet()).stream()
                .collect(Collectors.toMap(Product::getId, Function.identity()));

        Order order = new Order();
        order.setClient(client);
        quantities.forEach((productId, quantity) -> {
            Product product = products.get(productId);
            if (product == null) {
                throw new NotFoundException("Produit introuvable : " + productId);
            }
            OrderDetails detail = new OrderDetails();
            detail.setProduct(product);
            detail.setQuantity(quantity);
            detail.setUnitPrice(product.getPrice()); // prix lu en base, jamais envoyé par le client
            order.addDetail(detail);
        });
        order.recalculateTotal();

        return OrderMapper.toResponse(orderRepository.save(order));
    }

    public OrderResponse getById(Long id) {
        return OrderMapper.toResponse(findWithDetails(id));
    }

    public Page<OrderSummaryResponse> getAll(Pageable pageable) {
        return orderRepository.findAll(pageable).map(OrderMapper::toSummary);
    }

    public Page<OrderSummaryResponse> getByClient(Long clientId, Pageable pageable) {
        if (!clientRepository.existsById(clientId)) {
            throw new NotFoundException("Client introuvable : " + clientId);
        }
        return orderRepository.findByClientId(clientId, pageable).map(OrderMapper::toSummary);
    }

    @Transactional
    public OrderResponse updateStatus(Long id, OrderStatus newStatus) {
        Order order = findWithDetails(id);
        if (order.getStatus() == OrderStatus.CANCELLED) {
            throw new ConflictException("Une commande annulée ne peut plus changer de statut");
        }
        order.setStatus(newStatus);
        return OrderMapper.toResponse(order);
    }

    private Order findWithDetails(Long id) {
        return orderRepository.findWithDetailsById(id)
                .orElseThrow(() -> new NotFoundException("Commande introuvable : " + id));
    }
}
