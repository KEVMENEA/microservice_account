package acount.service;

import acount.entity.Account;

import java.util.List;

public interface AccountService {
    Account save(Account Account);

    List<Account> getAccounts();

    Account getById(Long id);

}
