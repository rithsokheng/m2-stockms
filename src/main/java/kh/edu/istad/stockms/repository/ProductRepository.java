package kh.edu.istad.stockms.repository;

import kh.edu.istad.stockms.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
