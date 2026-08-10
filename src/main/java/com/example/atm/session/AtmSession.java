package com.example.atm.session;
import com.example.atm.domain.Customer;
import org.springframework.stereotype.Component;
@Component
public class AtmSession{
 private Customer current;
 public void login(Customer c){current=c;}
 public void logout(){current=null;}
 public Customer requireCurrent(){if(current==null)throw new IllegalStateException("No customer is logged in");return current;}
}
