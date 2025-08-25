package graphql.demo.test.graphql;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;

@Controller
public class GraphqlController {

    @QueryMapping
    public Mono<String> sayHello() {
        return Mono.just("Say Hello, GraphQL World,Pankaj");
    }

    @QueryMapping
    public Mono<String> SayHelloWithName(@Argument String name) {
        return Mono.fromSupplier(()-> "Hello, GraphQL World,Pankaj,My Father Name  is " +name);
    }


    @QueryMapping
    public Mono<Integer> random() {
        return Mono.just(ThreadLocalRandom.current().nextInt(1,100))
                .delayElement(Duration.ofMillis(1000));
    }


}
