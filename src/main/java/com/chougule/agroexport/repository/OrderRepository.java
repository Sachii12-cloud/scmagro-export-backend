package com.chougule.agroexport.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.chougule.agroexport.entity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

}