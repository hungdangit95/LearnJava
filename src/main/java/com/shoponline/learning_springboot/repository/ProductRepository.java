package com.shoponline.learning_springboot.repository;

import com.shoponline.learning_springboot.entity.Product;
import com.shoponline.learning_springboot.enums.ProductStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByStatus(ProductStatus status);
}
