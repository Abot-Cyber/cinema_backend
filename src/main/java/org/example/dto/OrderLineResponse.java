package org.example.dto;

import java.math.BigDecimal;

public record OrderLineResponse(
        String name,
        int quantity,
        BigDecimal unitPrice,
        BigDecimal lineTotal
) {
}