package com.aruw.product.repository;

import reactor.core.publisher.Mono;
import com.aruw.product.model.Product;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

@Repository
public interface ProductRepository extends ReactiveCrudRepository<Product, Long> {

    Mono<Product> findByTitle(String title);

}