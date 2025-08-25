package graphql.demo.test.controller;


import graphql.demo.test.entity.AgeRangeFilter;
import graphql.demo.test.entity.Customer;
import graphql.demo.test.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Controller
public class CustomerController {

    @Autowired
    public CustomerService service;


    @QueryMapping
    public Flux<Customer> customers(){
        return this.service.allCustomers();
    }

    @QueryMapping
    public Mono<Customer> customerById(@Argument Integer id){
        return this.service.customerById(id);
    }

    @QueryMapping
    public  Flux<Customer> customerNameContains(@Argument  String name){
        return this.service.nameContain(name);
    }

    @QueryMapping
    public Flux<Customer> customerAgeBetween(@Argument AgeRangeFilter filter){
     return this.service.ageAgeFilter(filter);
    }
}
