package com.chougule.agroexport.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chougule.agroexport.entity.Order;
import com.chougule.agroexport.repository.OrderRepository;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository repository;

    @Override
    public List<Order> getAllOrders() {
        return repository.findAll();
    }

    @Override
    public Order getOrderById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Order saveOrder(Order order) {
        return repository.save(order);
    }

    @Override
    public Order updateOrder(Long id, Order order) {

        Order existing = repository.findById(id).orElse(null);

        if (existing != null) {

            existing.setOrderNumber(order.getOrderNumber());
            existing.setCustomerName(order.getCustomerName());
            existing.setProductName(order.getProductName());
            existing.setQuantity(order.getQuantity());
            existing.setTotalAmount(order.getTotalAmount());
            existing.setStatus(order.getStatus());

            return repository.save(existing);
        }

        return null;
    }

    @Override
    public void deleteOrder(Long id) {
        repository.deleteById(id);
    }
}