package com._RESTful_APIs.repository;

import com._RESTful_APIs.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
