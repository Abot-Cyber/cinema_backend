package org.example.dto;

public record EligibilityResponse(
        String category,
        boolean canBuyAlcohol,
        String message
) {
}
