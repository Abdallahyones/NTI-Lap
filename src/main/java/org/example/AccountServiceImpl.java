package org.example;


import org.example.annotation.myCacheable;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class AccountServiceImpl implements AccountService {
    @Override
    @myCacheable
    public String getAccountDetails(String accountId) {
        System.out.println("Fetching account details for ID: " + accountId);
        return "Account details for account ID: " + accountId;
    }


    @Override
    public void transfer(String fromAccount, String toAccount, double amount) {
        System.out.println("Transferring " + amount + " from " + fromAccount + " to " + toAccount);
    }

    @Override
    public void deposit(String account, double amount) {
        System.out.println("Depositing " + amount + " to " + account);
    }

    @Override
    public void withdraw(String account, double amount) {
        System.out.println("Withdrawing " + amount + " from " + account);
    }

    @Override
    public void getException() throws Exception {
        throw new Exception("This is a test exception");
    }

    @Override
    public String Processing(String accountId) {
        System.out.println("Processing account ID: " + accountId);
        return getAccountDetails(accountId);
    }

    @Override
    @myCacheable
    public String ProcessingWithCache(String accountId) {
        System.out.println("Processing account ID: " + accountId);
        return getAccountDetails(accountId);
    }


}
