package com._RESTful_APIs.service;

import com._RESTful_APIs.dto.ProductRequest;
import com._RESTful_APIs.dto.ProductResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {
    ProductResponse createProduct(ProductRequest request);

    List<ProductResponse> getAllProducts();

    Page<ProductResponse> getAllProducts(int page, int size);

    ProductResponse getProductById(Long id);

    ProductResponse updateProduct(Long id, ProductRequest request);

    ProductResponse updatePrice(Long id, Double price);

    void deleteProduct(Long id);
}
