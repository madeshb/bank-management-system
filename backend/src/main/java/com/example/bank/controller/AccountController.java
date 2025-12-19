package com.example.bank.controller;

import com.example.bank.entity.Account;
import com.example.bank.service.AccountService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping
    public Account createAccount(@RequestBody Account account) {
        return service.createAccount(account);
    }

    @GetMapping("/{accountNumber}")
    public Account getAccount(@PathVariable String accountNumber) {
        return service.getAccount(accountNumber);
    }

    @PostMapping("/{accountNumber}/deposit")
    public String deposit(@PathVariable String accountNumber,
                          @RequestParam double amount) {
        service.deposit(accountNumber, amount);
        return "Deposit successful";
    }

    @PostMapping("/{accountNumber}/withdraw")
    public String withdraw(@PathVariable String accountNumber,
                           @RequestParam double amount) {
        service.withdraw(accountNumber, amount);
        return "Withdrawal successful";
    }
}
