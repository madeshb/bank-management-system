package com.example.bank.service;

import com.example.bank.entity.Account;
import com.example.bank.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountService {

    private final AccountRepository repository;

    public AccountService(AccountRepository repository) {
        this.repository = repository;
    }

    public Account createAccount(Account account) {
        if (account.getBalance() < 0) {
            throw new RuntimeException("Initial balance cannot be negative");
        }
        return repository.save(account);
    }

    public Account getAccount(String accountNumber) {
        return repository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    @Transactional
    public void deposit(String accountNumber, double amount) {
        if (amount <= 0) {
            throw new RuntimeException("Deposit amount must be positive");
        }

        Account account = getAccount(accountNumber);
        account.setBalance(account.getBalance() + amount);
    }

    @Transactional
    public void withdraw(String accountNumber, double amount) {
        Account account = getAccount(accountNumber);

        if (amount <= 0) {
            throw new RuntimeException("Withdrawal amount must be positive");
        }

        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance() - amount);
    }
}
