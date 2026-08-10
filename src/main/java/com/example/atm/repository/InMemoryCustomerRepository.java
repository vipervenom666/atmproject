package com.example.atm.repository;
import com.example.atm.domain.Customer;
import org.springframework.stereotype.Repository;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
@Repository
public class InMemoryCustomerRepository implements CustomerRepository{
 private final Map<String,Customer> customers=new ConcurrentHashMap<>();
 public Optional<Customer> findByName(String name){return name==null?Optional.empty():Optional.ofNullable(customers.get(key(name)));}
 public Customer save(Customer c){customers.put(key(c.getName()),c);return c;}
 private String key(String s){return s.trim().toLowerCase();}
}
