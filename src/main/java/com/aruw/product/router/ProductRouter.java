package com.aruw.product.router;

import com.aruw.product.handler.ProductHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
@RequiredArgsConstructor
public class ProductRouter {

    private final ProductHandler productHandler;

    @Bean
    public RouterFunction<ServerResponse> productRoute() {
        return RouterFunctions.route()
                .GET("/products", productHandler::getAllProducts)
                .POST("/products", productHandler::createProduct)
                .PUT("/products/{id}", productHandler::updateProduct)
                .DELETE("/products/{id}", productHandler::deleteProduct)
                .GET("/products/{id}", productHandler::getProductById)
                .build();
    }

}