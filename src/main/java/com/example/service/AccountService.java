package com.example.service;

import com.example.entity.Account;
import com.example.repository.AccountRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@AllArgsConstructor
public class AccountService {
    private AccountRepository accountRepository;
    @Transactional
    public void deposite(Long accountId,double amount){
        Account account=accountRepository.findById(accountId)
                .orElseThrow(()->new RuntimeException("account not found"));
        account.setBalance(account.getBalance()+amount);
        accountRepository.save(account);
    }
    @Transactional
    public void withdraw(Long accountId,double amount){
        Account ac=accountRepository.findById(accountId)
                .orElseThrow(()->new RuntimeException("account not found"));
        if(ac.getBalance()<amount){
            throw new RuntimeException("Insufficient balance Transaction rolled back!");
        }
        ac.setBalance(ac.getBalance()-amount);
        accountRepository.save(ac);
    }

    @Transactional
    public void transfer(Long fromAccountId,Long toAccountId,double amount){
        withdraw(fromAccountId,amount);
        deposite(toAccountId,amount);
    }
}
