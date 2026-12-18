package org.example.dto;

import java.math.BigDecimal;
import java.util.List;

public record QuoteResponse(
        List<OrderLineResponse> lines,
        BigDecimal subtotal,
        BigDecimal coupleDiscount,
        BigDecimal bulkDiscount,
        BigDecimal total
) {
}