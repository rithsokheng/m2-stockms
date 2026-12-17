package kh.edu.istad.stockms.repository;

import kh.edu.istad.stockms.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository <Category, Integer> {
}
