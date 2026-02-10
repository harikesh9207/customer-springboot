package com.diviso.customer.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;

import com.diviso.customer.entity.Customer;
import com.diviso.customer.repository.CustomerRepository;

@Service
public class CustomerService {

@Autowired
private CustomerRepository customerRepository;
    
    
    public Customer createCustomer( Customer customer){
        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomer(){
        return customerRepository.findAll();
    }


    public Optional<Customer> getById(Long id){
        return customerRepository.findById(id);
    }


    public List<Customer> showAll(){
        return customerRepository.findAll();
    }


}
