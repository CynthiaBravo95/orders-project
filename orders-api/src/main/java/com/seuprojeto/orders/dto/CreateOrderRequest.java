package com.seuprojeto.orders.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateOrderRequest {

    @NotBlank
    private String customerName;

    @NotBlank
    private String address;

    public String getCustomerName() {
        return customerName;
    }

    public String getAddress() {
        return address;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
