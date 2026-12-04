package sn.unchk.coursunchk.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.coursunchk.entity.OrderDetails;

public interface OrderDetailsRepository extends JpaRepository<OrderDetails, Long> {
}
