package com.finance.exchange.model;

public record ApiResponse(
        String result,
        String base_code,
        String target_code,
        double conversion_rate,
        double conversion_result
) {
}