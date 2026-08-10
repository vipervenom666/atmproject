package com.example.atm.service;
import com.example.atm.domain.*;
import com.example.atm.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
@Service
public class AtmService{
 private final CustomerRepository repo;
 private final List<Debt> debts=new ArrayList<>();
 public AtmService(CustomerRepository repo){this.repo=repo;}
 public Customer login(String name){return repo.findByName(name).orElseGet(()->repo.save(new Customer(name)));}
 public Customer requireCustomer(String name){return repo.findByName(name).orElseThrow(()->new IllegalArgumentException("Customer '"+name+"' does not exist"));}
 public Money deposit(Customer c,Money amount){
  positive(amount); Money remaining=amount;
  for(Debt d:new ArrayList<>(debts)){
   if(!d.getDebtor().equals(c)) continue;
   Money p=min(remaining,d.getAmount());
   d.getCreditor().getAccount().deposit(p); d.reduce(p); remaining=remaining.subtract(p);
   if(remaining.isZero()) break;
  }
  debts.removeIf(Debt::isSettled);
  if(remaining.isPositive()) c.getAccount().deposit(remaining);
  return c.getAccount().getBalance();
 }
 public Money withdraw(Customer c,Money amount){positive(amount);c.getAccount().withdraw(amount);return c.getAccount().getBalance();}
 public TransferResult transfer(Customer source,String targetName,Money amount){
  positive(amount); Customer target=requireCustomer(targetName);
  if(source.equals(target)) throw new IllegalArgumentException("Cannot transfer money to yourself");
  Debt receivable=findDebt(target,source);
  if(receivable!=null){
   Money p=min(amount,receivable.getAmount()); receivable.reduce(p); debts.removeIf(Debt::isSettled);
   return new TransferResult(p,Money.ZERO,source.getAccount().getBalance());
  }
  Money available=min(amount,source.getAccount().getBalance());
  if(available.isPositive()){source.getAccount().withdraw(available);target.getAccount().deposit(available);}
  Money owed=amount.subtract(available);
  if(owed.isPositive()) addDebt(source,target,owed);
  return new TransferResult(available,owed,source.getAccount().getBalance());
 }
 public List<Debt> debtsOwedBy(Customer c){return debts.stream().filter(d->d.getDebtor().equals(c)).toList();}
 public List<Debt> debtsOwedTo(Customer c){return debts.stream().filter(d->d.getCreditor().equals(c)).toList();}
 private Debt findDebt(Customer debtor,Customer creditor){return debts.stream().filter(d->d.getDebtor().equals(debtor)&&d.getCreditor().equals(creditor)).findFirst().orElse(null);}
 private void addDebt(Customer debtor,Customer creditor,Money amount){
  Debt d=findDebt(debtor,creditor);
  if(d==null) debts.add(new Debt(debtor,creditor,amount));
  else {debts.remove(d);debts.add(new Debt(debtor,creditor,d.getAmount().add(amount)));}
 }
 private Money min(Money a,Money b){return a.compareTo(b)<=0?a:b;}
 private void positive(Money a){if(a==null||!a.isPositive())throw new IllegalArgumentException("Amount must be greater than zero");}
 public record TransferResult(Money transferred,Money newlyOwed,Money sourceBalance){}
}
