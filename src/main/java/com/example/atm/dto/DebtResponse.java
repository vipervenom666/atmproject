package com.example.atm.dto;
import com.example.atm.domain.Debt;
public record DebtResponse(String otherCustomer,String amount){
 public static DebtResponse from(Debt d){return new DebtResponse(d.getDebtor().getName(),d.getAmount().formatted());}
}
