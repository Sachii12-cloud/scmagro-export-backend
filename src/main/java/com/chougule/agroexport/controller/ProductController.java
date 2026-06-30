package com.chougule.agroexport.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.chougule.agroexport.entity.Product;
import com.chougule.agroexport.service.ProductService;

@RestController
@RequestMapping("/products")
@CrossOrigin(origins = "http://localhost:3000")
public class ProductController {

    @Autowired
    private ProductService productService;

    private final String UPLOAD_DIR = "uploads/";

    // ===================== ADD PRODUCT =====================

    @PostMapping
    public ResponseEntity<Product> saveProduct(

            @RequestParam("productName") String productName,
            @RequestParam("category") String category,
            @RequestParam("country") String country,
            @RequestParam("price") Double price,
            @RequestParam("quantity") Integer quantity,
            @RequestParam("image") MultipartFile image

    ) throws IOException {

        File folder = new File(UPLOAD_DIR);

        if (!folder.exists()) {
            folder.mkdirs();
        }

        String fileName = System.currentTimeMillis() + "_" + image.getOriginalFilename();

        Path path = Paths.get(UPLOAD_DIR + fileName);

        Files.copy(image.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);

        Product product = new Product();

        product.setProductName(productName);
        product.setCategory(category);
        product.setCountry(country);
        product.setPrice(price);
        product.setQuantity(quantity);
        product.setImageUrl(fileName);

        return ResponseEntity.ok(productService.saveProduct(product));
    }

    // ===================== GET ALL PRODUCTS =====================

    @GetMapping
    public List<Product> getProducts() {
        return productService.getAllProducts();
    }

    // ===================== GET PRODUCT BY ID =====================

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // ===================== UPDATE PRODUCT =====================

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(

            @PathVariable Long id,
            @RequestParam("productName") String productName,
            @RequestParam("category") String category,
            @RequestParam("country") String country,
            @RequestParam("price") Double price,
            @RequestParam("quantity") Integer quantity
    ) {

        Product product = productService.getProductById(id);

        product.setProductName(productName);
        product.setCategory(category);
        product.setCountry(country);
        product.setPrice(price);
        product.setQuantity(quantity);

        return ResponseEntity.ok(productService.saveProduct(product));
    }

    // ===================== DELETE PRODUCT =====================

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }
}