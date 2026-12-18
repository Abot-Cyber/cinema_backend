package org.example.service;

import org.example.enums.AttendanceType;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class PricingService {

    private static final BigDecimal COUPLE_RATE = new BigDecimal("0.10");
    private static final BigDecimal BULK_THRESHOLD = new BigDecimal("30.00");
    private static final BigDecimal BULK_DISCOUNT = new BigDecimal("5.00");

    public record Totals(
            BigDecimal subtotal,
            BigDecimal coupleDiscount,
            BigDecimal bulkDiscount,
            BigDecimal total
    ) {
    }

    public Totals calculate(BigDecimal subtotal, AttendanceType attendanceType) {
        // 1. couple discount: 10% of the subtotal
        BigDecimal couple = BigDecimal.ZERO;
        if (attendanceType == AttendanceType.COUPLE && subtotal.signum() > 0) {
            couple = subtotal.multiply(COUPLE_RATE);
        }
        couple = couple.setScale(2, RoundingMode.HALF_UP);

        // 2. bulk discount: $5 off when the bill after the couple discount is over $30
        BigDecimal afterCouple = subtotal.subtract(couple);
        BigDecimal bulk = afterCouple.compareTo(BULK_THRESHOLD) > 0 ? BULK_DISCOUNT : BigDecimal.ZERO;
        bulk = bulk.setScale(2, RoundingMode.HALF_UP);

        // 3. total, never below zero
        BigDecimal total = afterCouple.subtract(bulk).max(BigDecimal.ZERO).setScale(2, RoundingMode.HALF_UP);

        return new Totals(subtotal.setScale(2, RoundingMode.HALF_UP), couple, bulk, total);
    }
}