package graphql.demo.test.service;

import graphql.demo.test.entity.AgeRangeFilter;
import graphql.demo.test.entity.Customer;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class CustomerService {

    public  final Flux<Customer> flux= Flux.just(


            new Customer(1,"John Anna","DoeAnna@gmail.com","New York",30),
            new Customer(2,"John Kumar","DoeKumar@gmail.com","New York1",26),
            new Customer(3,"John Razak","DoeRazak@gmail.com","New York2",25),
            new  Customer(4,"John Deewakr","DoeDeewakr@gmail.com","New York3",23),
            new Customer(5,"John Ray","DoeRay@gmail.com","New York4",34),
            new Customer(6,"John Singh","DoeSingh@gmail.com","New York",34)
    );

    public  Flux<Customer> allCustomers(){
        return flux;
    }

    public Mono<Customer> customerById(Integer id){
        return flux.filter(
                customer -> customer.getId().equals(id)).next();
    }

    public Flux<Customer> nameContain(String name){
        return flux.filter(
                customer -> customer.getCity().equalsIgnoreCase(name));
    }

    public  Flux<Customer> ageAgeFilter(AgeRangeFilter filter){
        return flux.filter(
                c -> c.getAge() >= filter.getMinAge() && c.getAge()<=filter.getMaxAge()
        );
    }
}
