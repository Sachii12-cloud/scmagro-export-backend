package com.chougule.agroexport.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.chougule.agroexport.dto.DashboardDTO;
import com.chougule.agroexport.repository.CustomerRepository;
import com.chougule.agroexport.repository.OrderRepository;
import com.chougule.agroexport.repository.ProductRepository;
import com.chougule.agroexport.repository.ShipmentRepository;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin("*")
public class DashboardController {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ShipmentRepository shipmentRepository;

    @GetMapping
    public DashboardDTO getDashboardData() {

        return new DashboardDTO(
                productRepository.count(),
                customerRepository.count(),
                orderRepository.count(),
                shipmentRepository.count()
        );
    }
}