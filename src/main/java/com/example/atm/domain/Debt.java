package com.example.atm.domain;
public class Debt{
 private final Customer debtor,creditor;
 private Money amount;
 public Debt(Customer debtor,Customer creditor,Money amount){
  if(debtor.equals(creditor)) throw new IllegalArgumentException("A customer cannot owe themselves");
  if(amount==null||!amount.isPositive()) throw new IllegalArgumentException("Debt amount must be greater than zero");
  this.debtor=debtor;this.creditor=creditor;this.amount=amount;
 }
 public Customer getDebtor(){return debtor;}
 public Customer getCreditor(){return creditor;}
 public Money getAmount(){return amount;}
 public void reduce(Money payment){
  if(payment==null||!payment.isPositive()||payment.isGreaterThan(amount)) throw new IllegalArgumentException("Invalid debt payment");
  amount=amount.subtract(payment);
 }
 public boolean isSettled(){return amount.isZero();}
}
