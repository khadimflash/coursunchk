package sn.unchk.coursunchk.repository;

import sn.unchk.coursunchk.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
    boolean existsByName(String name);

    boolean existsByNameAndIdNot(String name, Long id);
}
