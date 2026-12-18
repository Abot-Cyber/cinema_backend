package org.example.dto;

import org.example.enums.Audience;
import org.example.enums.ItemType;

import java.math.BigDecimal;

public record MenuItemResponse(
        String code,
        String name,
        BigDecimal price,
        ItemType type,
        Audience audience

) {
}
