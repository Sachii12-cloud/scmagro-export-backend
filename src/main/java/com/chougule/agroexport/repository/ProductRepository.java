package com.chougule.agroexport.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chougule.agroexport.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}