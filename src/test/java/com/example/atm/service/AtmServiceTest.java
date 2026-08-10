package com.example.atm.service;
import com.example.atm.domain.*;
import com.example.atm.repository.InMemoryCustomerRepository;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
class AtmServiceTest{
 AtmService s; Customer alice,bob;
 @BeforeEach void setUp(){s=new AtmService(new InMemoryCustomerRepository());alice=s.login("Alice");bob=s.login("Bob");}
 @Test void deposit(){s.deposit(alice,Money.of("100"));assertEquals(Money.of("100"),alice.getAccount().getBalance());}
 @Test void insufficientWithdrawal(){s.deposit(alice,Money.of("50"));assertThrows(IllegalArgumentException.class,()->s.withdraw(alice,Money.of("60")));}
 @Test void transferCreatesDebt(){s.deposit(bob,Money.of("80"));var r=s.transfer(bob,"Alice",Money.of("100"));assertEquals(Money.of("80"),r.transferred());assertEquals(Money.of("20"),r.newlyOwed());assertEquals(Money.of("20"),s.debtsOwedBy(bob).getFirst().getAmount());}
 @Test void depositRepaysDebt(){s.deposit(bob,Money.of("80"));s.transfer(bob,"Alice",Money.of("100"));s.deposit(bob,Money.of("10"));assertEquals(Money.of("10"),alice.getAccount().getBalance());assertEquals(Money.of("10"),s.debtsOwedBy(bob).getFirst().getAmount());}
 @Test void creditorTransferReducesDebt(){s.deposit(bob,Money.of("80"));s.transfer(bob,"Alice",Money.of("100"));s.transfer(alice,"Bob",Money.of("5"));assertEquals(Money.of("80"),alice.getAccount().getBalance());assertEquals(Money.of("15"),s.debtsOwedBy(bob).getFirst().getAmount());}
}
