package com.diviso.customer.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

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


    public Customer getCustomerById( Long id){
        return customerRepository.findById(id);
    }


    public Customer updateCustomer( long id,  Customer customer ){
        customer.setId(id);
        return customerRepository.save(customer);
    }

    public List<Customer> showAll(){
        return customerRepository.findAll();
    }


}
