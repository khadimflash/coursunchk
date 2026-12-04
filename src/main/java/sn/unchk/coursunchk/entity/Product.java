package sn.unchk.coursunchk.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "Product")
public class Product {

    @Id//define primary key like d
    @GeneratedValue(strategy = GenerationType.IDENTITY)//permet l'autoIncrementation
    private Long id;
    @Column(nullable = false, unique = true, length = 150)
    private String name;
    @Column(length = 500)
    private String description;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;
    @Column(length = 100)
    private String category;
    @OneToMany(mappedBy = "product")
    private List<OrderDetails> orderDetails = new ArrayList<>();
}
