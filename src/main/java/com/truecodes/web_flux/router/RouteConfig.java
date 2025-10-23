package com.truecodes.web_flux.router;

import com.truecodes.web_flux.handler.CustomerHandler;
import com.truecodes.web_flux.handler.CustomerStreamHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class RouteConfig {

    @Autowired
    private CustomerHandler customerHandler;
    @Autowired
    private CustomerStreamHandler customerHandlerStream;

    @Bean
    public RouterFunction<ServerResponse> routerFunction(){
        return RouterFunctions.route()
                .GET("/router/customers", request -> customerHandler.loadCustomers())
                .GET("router/customers/stream", request -> customerHandlerStream.loadCustomers())
                .GET("/router/customers/{input}", request -> customerHandler.filterCustomerById(request))
                .POST("/router/customer/save", request -> customerHandler.saveCustomer(request))
                .build();
    }
}
