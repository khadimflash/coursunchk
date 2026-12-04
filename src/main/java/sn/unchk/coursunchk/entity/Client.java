package sn.unchk.coursunchk.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@Setter
@Getter
@Entity
public class Client {
    @Id //definition du cles primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY) //allow us to autoincrement row in database
    private Long id;
    @Column(length = 150, nullable = false)
    private String firstName;
    @Column(length = 150, nullable = false)
    private String lastName;
    @Column( nullable = false, unique = true)
    private String email;
    @OneToMany(mappedBy = "client")
    private List<Order> orders = new ArrayList<>();
}
