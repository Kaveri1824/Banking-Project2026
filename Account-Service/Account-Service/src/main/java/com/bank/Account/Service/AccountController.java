
package com.bank.Account.Service;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import com.bank.Account.Service.AccountEntity;
@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountRepository accountRepository;

    public AccountController(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    // Create a new account
    @PostMapping
    public AccountEntity createAccount(@RequestBody AccountEntity account) {
        return accountRepository.save(account);
    }

    // Get all accounts
    @GetMapping
    public List<AccountEntity> getAllAccounts() {
        return accountRepository.findAll();
    }

    // Get account by ID
    @GetMapping("/{id}")
    public AccountEntity getAccountById(@PathVariable Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Account not found with ID: " + id));
    }

    // Delete account by ID
    @DeleteMapping("/{id}")
    public String deleteAccount(@PathVariable Long id) {

        if (!accountRepository.existsById(id)) {
            throw new RuntimeException("Account not found with ID: " + id);
        }

        accountRepository.deleteById(id);

        return "Account deleted successfully";
    }
}
