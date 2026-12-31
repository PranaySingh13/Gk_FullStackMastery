package com._RESTful_APIs.mapper;

import com._RESTful_APIs.dto.ProductRequest;
import com._RESTful_APIs.dto.ProductResponse;
import com._RESTful_APIs.entity.Product;
import org.springframework.stereotype.Component;

//This is called response transformation or mapping.
@Component
public class ProductMapper {
    public Product toEntity(ProductRequest productRequest) {
        return new Product(productRequest.name(),
                productRequest.price(),
                productRequest.description());
    }

    public ProductResponse toResponse(Product product) {
        return new ProductResponse(product.getId(), product.getName(),
                product.getPrice(),
                product.getDescription());
    }

}
