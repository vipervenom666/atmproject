package com.example.atm.dto;
import com.example.atm.domain.*;
import java.util.List;
public record AccountResponse(String customer,String balance,List<DebtResponse> owed,List<DebtResponse> owedTo){
 public static AccountResponse from(Customer c,List<Debt> owed,List<Debt> owedTo){
  return new AccountResponse(c.getName(),c.getAccount().getBalance().formatted(),owed.stream().map(DebtResponse::from).toList(),owedTo.stream().map(DebtResponse::from).toList());
 }
}
