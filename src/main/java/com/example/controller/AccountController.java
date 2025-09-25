package com.example.controller;

import com.example.entity.Account;
import com.example.repository.AccountRepository;
import com.example.service.AccountService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
public class AccountController {
    private AccountService accountService;
    private AccountRepository accountRepository;

    @PostMapping
    public Account createAccount(@RequestBody Account account)
    {
        return accountRepository.save(account);
    }
    @GetMapping
    public List<Account> getAllAccounts()
    {
        return accountRepository.findAll();
    }

    @PostMapping("/deposite/{id}/{amount}")
    public String deposite(@PathVariable Long id,@PathVariable Double amount)
    {
        accountService.deposite(id,amount);
        return "successfully deposited";
    }
//
    @PostMapping("/withdraw/{id}/{amount}")
    public String withdraw(@PathVariable Long id,@PathVariable Double amount)
    {
        try {
            accountService.withdraw(id, amount);
            return "successfully withdrawn";
        }
        catch (Exception e)
        {
            return "failed to withdraw";
        }
    }

    @PostMapping("/transfer/{fromId}/{toId}/{amount}")
    public String transfer(@PathVariable Long fromId,@PathVariable Long toId,@PathVariable Double amount)
    {
        try {
            accountService.transfer(fromId, toId, amount);
            return "successfully transferred";
        }
        catch (Exception e)
        {
            return e.getMessage();
        }

    }









}
