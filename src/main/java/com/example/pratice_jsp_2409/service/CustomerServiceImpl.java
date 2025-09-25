package com.example.pratice_jsp_2409.service;

import com.example.pratice_jsp_2409.model.Customer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CustomerServiceImpl implements CustomerService {
    private static Map<Integer, Customer> customers;

    static {
        customers = new HashMap<>();
         customers.put(1,new Customer(1,"Tom","","Beijing"));
         customers.put(2,new Customer(2,"Jerry","","Shanghai"));
         customers.put(3,new Customer(3,"Jack","","Guangzhou"));
         customers.put(4,new Customer(4,"Lily","","Nanjing"));
         customers.put(5,new Customer(5,"Mike","","Shenzhen"));

    }

    @Override
    public List<Customer> findAll() {
        return new ArrayList<>(customers.values());
    }

    @Override
    public Customer findById(int id) {
        return customers.get(id);
    }

    @Override
    public void save(Customer customer) {
        customers.put(customer.getId(),customer);

    }

    @Override
    public void update(int id, Customer customer) {
        customers.put(id,customer);

    }

    @Override
    public void delete(int id) {
        customers.remove(id);
    }
}
