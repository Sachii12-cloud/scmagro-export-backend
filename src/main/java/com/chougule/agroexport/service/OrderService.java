package com.chougule.agroexport.service;

import java.util.List;

import com.chougule.agroexport.entity.Order;

public interface OrderService {

    List<Order> getAllOrders();

    Order getOrderById(Long id);

    Order saveOrder(Order order);

    Order updateOrder(Long id, Order order);

    void deleteOrder(Long id);
}