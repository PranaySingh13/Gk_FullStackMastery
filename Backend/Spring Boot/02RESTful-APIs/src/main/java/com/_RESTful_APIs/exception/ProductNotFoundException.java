package com._RESTful_APIs.exception;

//Creating Custom Exceptions
public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(Long id) {
        super("Product not found with id: " + id);
    }
}
