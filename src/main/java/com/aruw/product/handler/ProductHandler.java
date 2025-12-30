package com.aruw.product.handler;

import com.aruw.product.model.Product;
import com.aruw.product.repository.ProductRepository;
import com.aruw.product.utils.ErrorUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class ProductHandler {

    private final ProductRepository productRepository;

    public Mono<ServerResponse> getAllProducts(ServerRequest request) {
        Flux<Product> products = productRepository.findAll();

        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(products, Product.class);
    }

    public Mono<ServerResponse> createProduct(ServerRequest request) {
        return request.bodyToMono(Product.class)
                .doOnNext(product -> log.info("[CREATE PRODUCT] - {}", product))
                .flatMap(product ->
                        productRepository.findByTitle(product.getTitle())
                                .flatMap(existingProduct -> {
                                    log.warn("Product with name '{}' already exists", product.getTitle());
                                    return ServerResponse.status(HttpStatus.CONFLICT)
                                            .bodyValue(ErrorUtils.conflict(product));
                                })
                                .switchIfEmpty(
                                        productRepository.save(product)
                                        .flatMap(saved -> ServerResponse.ok().bodyValue(saved))
                                )
                )
                .onErrorResume(e -> {
                    log.error("Failed to process request: {}", e.toString(), e);
                    return ServerResponse
                            .badRequest()
                            .bodyValue(ErrorUtils.badRequest());
                });
    }

    public Mono<ServerResponse> updateProduct(ServerRequest request) {
        Long id = Long.valueOf(request.pathVariable("id"));

        return productRepository.findById(id)
                .doOnNext(product -> log.info("[UPDATE PRODUCT] - ID:{}", id))
                .flatMap(existing -> request.bodyToMono(Product.class)
                        .flatMap(newProduct -> {
                            newProduct.setId(existing.getId());
                            return productRepository.save(newProduct);
                        }))
                .flatMap(updated -> ServerResponse.ok().bodyValue(updated))
                .switchIfEmpty(
                        ServerResponse.status(HttpStatus.NOT_FOUND)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(ErrorUtils.notFound(id))
                );
    }

    public Mono<ServerResponse> deleteProduct(ServerRequest request) {
        Long id = Long.valueOf(request.pathVariable("id"));

        return productRepository.findById(id)
                .doOnNext(product -> log.info("[DELETE PRODUCT] - ID:{}", id))
                .flatMap(product -> productRepository.delete(product)
                        .then(ServerResponse.noContent().build()))
                .switchIfEmpty(
                        ServerResponse.status(HttpStatus.NOT_FOUND)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(ErrorUtils.notFound(id))
                );
    }

    public Mono<ServerResponse> getProductById(ServerRequest request) {
        Long id = Long.valueOf(request.pathVariable("id"));

        return productRepository.findById(id)
                .doOnNext(product -> log.info("[GET PRODUCT BY ID] - ID:{}", id))
                .flatMap(product -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(product))
                .switchIfEmpty(
                        ServerResponse.status(HttpStatus.NOT_FOUND)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(ErrorUtils.notFound(id))
                );
    }

}