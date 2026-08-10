package com.example.atm.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
public record TransferRequest(@NotBlank String target,@NotBlank @Pattern(regexp="^\\d+(\\.\\d{1,2})?$") String amount){}
