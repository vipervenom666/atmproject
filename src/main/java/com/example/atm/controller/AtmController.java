package com.example.atm.controller;
import com.example.atm.domain.*;
import com.example.atm.dto.*;
import com.example.atm.service.AtmService;
import com.example.atm.session.AtmSession;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/atm")
public class AtmController{
 private final AtmService service; private final AtmSession session;
 public AtmController(AtmService service,AtmSession session){this.service=service;this.session=session;}
 @GetMapping("/health") public MessageResponse health(){return new MessageResponse("ATM is running");}
 @PostMapping("/login") public AccountResponse login(@Valid @RequestBody LoginRequest r){Customer c=service.login(r.name());session.login(c);return account();}
 @PostMapping("/deposit") public AccountResponse deposit(@Valid @RequestBody AmountRequest r){service.deposit(session.requireCurrent(),money(r.amount()));return account();}
 @PostMapping("/withdraw") public AccountResponse withdraw(@Valid @RequestBody AmountRequest r){service.withdraw(session.requireCurrent(),money(r.amount()));return account();}
 @PostMapping("/transfer") public AccountResponse transfer(@Valid @RequestBody TransferRequest r){service.transfer(session.requireCurrent(),r.target(),money(r.amount()));return account();}
 @PostMapping("/logout") public MessageResponse logout(){Customer c=session.requireCurrent();session.logout();return new MessageResponse("Goodbye, "+c.getName()+"!");}
 @GetMapping("/account") public AccountResponse account(){Customer c=session.requireCurrent();return AccountResponse.from(c,service.debtsOwedBy(c),service.debtsOwedTo(c));}
 private Money money(String s){try{return Money.of(s);}catch(Exception e){throw new IllegalArgumentException("Invalid monetary amount");}}
}
