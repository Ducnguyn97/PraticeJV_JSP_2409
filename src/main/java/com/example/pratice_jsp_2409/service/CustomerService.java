package com.example.pratice_jsp_2409.service;

import com.example.pratice_jsp_2409.model.Customer;

import java.util.List;

public interface CustomerService {
    List<Customer> findAll();
    Customer findById(int id);
    void save(Customer customer);
    void update(int id,Customer customer);
    void delete(int id);

}
