package com.truecodes.web_flux.dao;

import com.truecodes.web_flux.dto.Customer;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Component
public class CustomerDao {

    public static void sleepExecution(){
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Customer> getCustomerList(){
        return IntStream.rangeClosed(0,50).
                peek(CustomerDao -> sleepExecution()).
                peek(i-> System.out.println("Processed for : "+i)).
                mapToObj(i-> new Customer(i, "Customer"+i)).
                collect(Collectors.toList());

    }

    public Flux<Customer> getCustomerListStream(){
        return Flux.range(0,50).
                delayElements(Duration.ofSeconds(1)).
                doOnNext(i-> System.out.println("Processed count in stream flow for : "+i)).
                map(i-> new Customer(i, "Customer"+i));
    }

    public Flux<Customer> getCustomers(){
        return Flux.range(0,50).
                doOnNext(i-> System.out.println("Processed count in stream flow for : "+i)).
                map(i-> new Customer(i, "Customer"+i));
    }

}
