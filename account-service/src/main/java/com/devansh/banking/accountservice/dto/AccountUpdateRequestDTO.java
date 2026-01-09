package com.devansh.banking.accountservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class AccountUpdateRequestDTO {

    @NotBlank(message = "Customer name is required")
    private String customerName;

    @NotNull(message = "Balance is required")
    @Positive(message = "Balance must be greater than zero")
    private Double balance;

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }
}
