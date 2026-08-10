package com.example.atm.domain;
import java.util.Objects;
public class Customer{
 private final String name;
 private final Account account=new Account();
 public Customer(String name){
  if(name==null||name.isBlank()) throw new IllegalArgumentException("Customer name must not be blank");
  this.name=name.trim();
 }
 public String getName(){return name;}
 public Account getAccount(){return account;}
 public boolean equals(Object o){return o instanceof Customer c && name.equalsIgnoreCase(c.name);}
 public int hashCode(){return Objects.hash(name.toLowerCase());}
}
