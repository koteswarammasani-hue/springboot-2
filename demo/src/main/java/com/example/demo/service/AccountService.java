package com.example.demo.service;

import com.example.demo.repository.TransactionRepository;
import com.example.demo.entity.TransactionEntity;
import com.example.demo.entity.accountentity;
import com.example.demo.repository.accountrepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class AccountService {

    private final accountrepository repository;
    public AccountService(accountrepository repository) {
        this.repository = repository;
    }
    // Create account
    public accountentity createaccount(accountentity account) {
        return repository.save(account);
    }
    //Get Account
    public accountentity getAccount(Long id) {
        return repository.findById(id)
                .orElseThrow(()  -> new RuntimeException("Account not found"));
    }
    //Get All
    public List<accountentity> getAllAccounts() {
        return repository.findAll();
    }
    //Deposit
    public accountentity deposit(Long id, double amount) {
        accountentity acc = getAccount(id);
        acc.setBalance(acc.getBalance() + amount);
        return repository.save(acc);
    }
    // Withdraw
    public accountentity withdraw(Long id, double amount) {
        accountentity acc = getAccount(id);

        if (acc.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        acc.setBalance(acc.getBalance() - amount);
        return repository.save(acc);
    }

    // Delete
    public void deleteAccount(Long id) {
        repository.deleteById(id);
    }
}
