package com.truecodes.web_flux.service;

import com.truecodes.web_flux.dao.CustomerDao;
import com.truecodes.web_flux.dto.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;

@Service
public class CustomerService {


    @Autowired
    private CustomerDao customerDao;

    public List<Customer> loadAllCustomers(){
        long start = System.currentTimeMillis();
        List<Customer> customers = customerDao.getCustomerList();
        long end = System.currentTimeMillis();
        System.out.println("total execution time: "+ (end-start)+ " start: "+start+" end: "+end);
        return customers;

    }

    public Flux<Customer> loadAllCustomersStream(){
        long start = System.currentTimeMillis();
        Flux<Customer> customers = customerDao.getCustomerListStream();
        long end = System.currentTimeMillis();
        System.out.println("total execution time: "+ (end-start)+ " start: "+start+" end: "+end);
        return customers;

    }
}
