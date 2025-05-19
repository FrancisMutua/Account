package com.bank.account.controller;

import com.bank.account.entity.Account;
import com.bank.account.repo.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import jakarta. persistence.criteria.Predicate;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountRepository accountRepository;

    @GetMapping
    public Page<Account> getAccounts(@RequestParam(required = false) String iban,
                                     @RequestParam(required = false) String bicSwift,
                                     Pageable pageable) {
        return accountRepository.findAll((root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (iban != null) predicates.add(cb.equal(root.get("iban"), iban));
            if (bicSwift != null) predicates.add(cb.equal(root.get("bicSwift"), bicSwift));
            return cb.and(predicates.toArray(new Predicate[0]));
        }, pageable);
    }

    @PostMapping
    public Account createAccount(@RequestBody Account account) {
        account.setAccountId(UUID.randomUUID().toString());
        return accountRepository.save(account);
    }

    @PutMapping("/{id}")
    public Account updateAccount(@PathVariable String id, @RequestBody Account update) {
        Account acc = accountRepository.findById(id).orElseThrow();
        acc.setIban(update.getIban());
        acc.setBicSwift(update.getBicSwift());
        return accountRepository.save(acc);
    }

    @DeleteMapping("/{id}")
    public void deleteAccount(@PathVariable String id) {
        accountRepository.deleteById(id);
    }
}

