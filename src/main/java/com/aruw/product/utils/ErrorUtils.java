package com.aruw.product.utils;

import com.aruw.product.dto.ErrorResponse;
import com.aruw.product.model.Product;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ErrorUtils {

    public static ErrorResponse notFound(long id) {
        return new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                LocalDateTime.now(),
                "Product not found",
                List.of("Product with ID:" + id + " does not exist")
        );
    }

    public static ErrorResponse conflict(Product product) {
        return new ErrorResponse(
                HttpStatus.CONFLICT.value(),
                LocalDateTime.now(),
                "Product conflict",
                List.of("Product with NAME:" + product.getTitle() + " already exists")
        );
    }

    public static ErrorResponse badRequest() {
        List<String> details = new ArrayList<>();

        return new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                LocalDateTime.now(),
                "Bad request",
                details
        );
    }

}