package com.example.demo.controller;

import com.example.demo.entity.accountentity;
import com.example.demo.service.AccountService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class accountcontroller {

    private final AccountService service;

    public accountcontroller(AccountService service) {
        this.service = service;
    }

    // Create
    @PostMapping
    public accountentity create(@RequestBody accountentity account) {
        return service.createaccount(account);
    }

    // Get One
    @GetMapping("/{id}")
    public accountentity get(@PathVariable Long id) {
        return service.getAccount(id);
    }

    // Get All
    @GetMapping
    public List<accountentity> getAll() {
        return service.getAllAccounts();
    }

    // Deposit
    @PutMapping("/{id}/deposit")
    public accountentity deposit(@PathVariable Long id, @RequestParam double amount) {
        return service.deposit(id, amount);
    }

    // Withdraw
    @PutMapping("/{id}/withdraw")
    public accountentity withdraw(@PathVariable Long id, @RequestParam double amount) {
        return service.withdraw(id, amount);
    }

    // Delete
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteAccount(id);
        return "Account deleted successfully";
    }
}