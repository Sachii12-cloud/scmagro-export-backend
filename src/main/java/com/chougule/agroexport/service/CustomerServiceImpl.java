package com.chougule.agroexport.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chougule.agroexport.entity.Customer;
import com.chougule.agroexport.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository repository;

    @Override
    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    @Override
    public Customer getCustomerById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Customer saveCustomer(Customer customer) {
        return repository.save(customer);
    }

    @Override
    public Customer updateCustomer(Long id, Customer customer) {

        Customer existing = repository.findById(id).orElse(null);

        if (existing != null) {

            existing.setCustomerName(customer.getCustomerName());
            existing.setEmail(customer.getEmail());
            existing.setPhone(customer.getPhone());
            existing.setAddress(customer.getAddress());
            existing.setCountry(customer.getCountry());

            return repository.save(existing);
        }

        return null;
    }

    @Override
    public void deleteCustomer(Long id) {
        repository.deleteById(id);
    }

}