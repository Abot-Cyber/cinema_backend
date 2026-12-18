package org.example.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class CartLine {

    @NotBlank(message = "itemCode is required")
    private String itemCode;

    @Min(value = 1, message = "quantity must be at least 1")
    @Max(value = 20, message = "quantity must be 20 or less")
    private int quantity;

    public CartLine() {
    }

    public String getItemCode() { return itemCode; }
    public void setItemCode(String itemCode) { this.itemCode = itemCode; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}