package com.example.atm.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
public record AmountRequest(@NotBlank(message="Amount is required") @Pattern(regexp="^\\d+(\\.\\d{1,2})?$",message="Amount must be a valid monetary value") String amount){}
