package org.example.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(
        Long orderId,
        String customerName,
        List<OrderLineResponse> lines,
        BigDecimal subtotal,
        BigDecimal coupleDiscount,
        BigDecimal bulkDiscount,
        BigDecimal total,
        LocalDateTime createdAt
) {
}