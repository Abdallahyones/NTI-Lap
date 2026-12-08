package org.example;

import org.example.annotation.myCacheable;
import org.springframework.stereotype.Component;

@Component
public interface AccountService {
    @myCacheable
    String getAccountDetails(String accountId);
    void transfer(String fromAccount, String toAccount, double amount);
    void deposit(String account, double amount);
    void withdraw(String account, double amount);
    void getException() throws Exception;
    String Processing(String accountId);
    @myCacheable
    String ProcessingWithCache(String accountId);

}
