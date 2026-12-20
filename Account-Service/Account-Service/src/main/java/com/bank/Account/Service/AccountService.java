package com.bank.Account.Service;


import java.util.List;

public interface AccountService {

    AccountEntity createAccount(AccountEntity account);

    List<AccountEntity> getAllAccounts();

    AccountEntity getAccountById(Long id);

    void deleteAccount(Long id);
}
