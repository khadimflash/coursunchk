package sn.unchk.coursunchk.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.coursunchk.entity.Order;

import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // charge la commande avec ses lignes et leurs produits en une seule requête (évite le N+1)
    @EntityGraph(attributePaths = {"client", "orderDetails", "orderDetails.product"})
    Optional<Order> findWithDetailsById(Long id);

    Page<Order> findByClientId(Long clientId, Pageable pageable);
}
