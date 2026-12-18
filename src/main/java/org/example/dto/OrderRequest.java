package org.example.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.example.enums.AttendanceType;

import java.util.List;

public class OrderRequest {

    @NotBlank(message = "customerName is required")
    private String customerName;

    @Min(value = 1, message = "age must be at least 1")
    @Max(value = 120, message = "age must be 120 or less")
    private int age;

    @NotNull(message = "attendanceType is required (SINGLE or COUPLE)")
    private AttendanceType attendanceType;

    @NotEmpty(message = "items must not be empty")
    @Valid
    private List<CartLine> items;

    public OrderRequest() {
    }

    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public AttendanceType getAttendanceType() {
        return attendanceType;
    }

    public void setAttendanceType(AttendanceType attendanceType) {
        this.attendanceType = attendanceType;
    }

    public List<CartLine> getItems() {
        return items;
    }

    public void setItems(List<CartLine> items) {
        this.items = items;
    }
}