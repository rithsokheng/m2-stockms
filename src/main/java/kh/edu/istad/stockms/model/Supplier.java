package kh.edu.istad.stockms.model;

import io.swagger.v3.oas.models.media.UUIDSchema;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.AnyDiscriminatorImplicitValues;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table
public class Supplier {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false, unique = true, length = 100)
    private String name;
    @Column(nullable = false, unique = true,length = 12)
    private String phoneNumber;
    @Column(nullable = false, unique = true,length = 20)
    private String email;
    @Column(nullable = false, unique = true,length = 150)
    private String address;
    @Column(nullable = false)
    private Instant createdAt;
    private Instant updatedAt;

    @OneToMany(mappedBy = "supplier")
    private List<Product> products;

}
