package com.truecodes.web_flux;

import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class MonoFluxTest {

    @Test
    public void testMono(){
        Mono<?> stringMono = Mono.just("true-codes")
                .then(Mono.error(new RuntimeException("exception occurred")))
                .log();
            stringMono.subscribe(System.out::println, (e)->System.out.println(e.getMessage()));
    }

    @Test
    public void testFlux(){
        Flux<String> stringFlux = Flux.just("method1","method12","method13","method14","method15")
                .concatWithValues("Aws")
                .concatWith(Flux.error(new RuntimeException("exception at flux")))
                .log();
        stringFlux.subscribe(System.out::println, (e)->System.out.println(e.getMessage()));
    }
}
