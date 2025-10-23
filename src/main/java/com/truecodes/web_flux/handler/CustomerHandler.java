package com.truecodes.web_flux.handler;

import com.truecodes.web_flux.dao.CustomerDao;
import com.truecodes.web_flux.dto.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class CustomerHandler {
    @Autowired
    private CustomerDao customerDao;

    public Mono<ServerResponse> loadCustomers(){
        Flux<Customer> customerDaoFlux = customerDao.getCustomers();
        return ServerResponse.ok().body(customerDaoFlux, Customer.class);
    }

    public Mono<ServerResponse> filterCustomerById(ServerRequest request){
        int customerId = Integer.valueOf(request.pathVariable("input"));
//        Flux<Customer> customerDaoFlux = customerDao.getCustomers();
        Mono<Customer> customerMono = customerDao.getCustomers().filter(customer -> customer.getId()==customerId).next();

        return ServerResponse.ok().body(customerMono, Customer.class);
    }

    public Mono<ServerResponse> saveCustomer(ServerRequest request){
        Mono<Customer> customerMono = request.bodyToMono(Customer.class);
        Mono<String> serverResponseForSave = customerMono.map(customer -> customer.getId() + ":" + customer.getName());

        return ServerResponse.ok().body(serverResponseForSave, String.class);
    }
}
