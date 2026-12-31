package com._RESTful_APIs.service;

import com._RESTful_APIs.dto.ProductRequest;
import com._RESTful_APIs.dto.ProductResponse;
import com._RESTful_APIs.entity.Product;
import com._RESTful_APIs.mapper.ProductMapper;
import com._RESTful_APIs.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/*
A widely recommended pattern is to put @Transactional(readOnly = true) at the class level, and then explicitly add @Transactional (which defaults to readOnly = false) only on methods that insert, update, or delete data. This improves performance on reads while keeping write operations explicit and safe.
*/
@Service
@Transactional(readOnly = true)
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    public ProductServiceImpl(ProductRepository repository, ProductMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public ProductResponse createProduct(ProductRequest request) {
        Product product = mapper.toEntity(request);
        Product savedProduct = repository.save(product);
        return mapper.toResponse(savedProduct);
    }

    @Override
    public List<ProductResponse> getAllProducts() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Override
    public Page<ProductResponse> getAllProducts(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("id").descending());
        return repository.findAll(pageRequest).map(mapper::toResponse);
    }

    @Override
    public ProductResponse getProductById(Long id) {
        Optional<Product> product = repository.findById(id);
        return mapper.toResponse(product.get());
    }

    @Override
    public ProductResponse updateProduct(Long id, ProductRequest request) {
        return null;
    }

    @Override
    public ProductResponse updatePrice(Long id, Double price) {
        return null;
    }

    @Override
    public void deleteProduct(Long id) {

    }
}
