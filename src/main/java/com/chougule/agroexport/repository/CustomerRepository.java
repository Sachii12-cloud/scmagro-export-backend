package com.chougule.agroexport.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.chougule.agroexport.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
