package com.example.atm.domain;
public class Account{
 private Money balance=Money.ZERO;
 public Money getBalance(){return balance;}
 public void deposit(Money amount){requirePositive(amount); balance=balance.add(amount);}
 public void withdraw(Money amount){
  requirePositive(amount);
  if(amount.isGreaterThan(balance)) throw new IllegalArgumentException("Insufficient balance");
  balance=balance.subtract(amount);
 }
 private void requirePositive(Money amount){
  if(amount==null||!amount.isPositive()) throw new IllegalArgumentException("Amount must be greater than zero");
 }
}
