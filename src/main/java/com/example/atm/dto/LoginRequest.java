package com.example.atm.dto;
import jakarta.validation.constraints.NotBlank;
public record LoginRequest(@NotBlank(message="Name must not be blank") String name){}
