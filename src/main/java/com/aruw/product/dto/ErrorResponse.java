package com.aruw.product.dto;

import java.time.LocalDateTime;
import java.util.List;

public record ErrorResponse(
    Integer code,
    LocalDateTime timestamp,
    String description,
    List<String> details
) { }
