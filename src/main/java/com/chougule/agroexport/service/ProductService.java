package com.chougule.agroexport.service;

import java.util.List;

import com.chougule.agroexport.entity.Product;

public interface ProductService {

    // Save Product
    Product saveProduct(Product product);

    // Get All Products
    List<Product> getAllProducts();

    // Delete Product
    void deleteProduct(Long id);
    
    Product getProductById(Long id);


}