package com.chisumo.java;

import com.chisumo.java.domain.Account;
import com.chisumo.java.repository.AccountRepository;



//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {
        AccountRepository accountRepository = new AccountRepository();
        Account account1 = accountRepository.getAccountById(1);

        System.out.println("Account details");
        System.out.println("id: " + account1.getId());
        System.out.println("name: " + account1.getName());
        System.out.println("balance: " + account1.getBalance());

        account1.setBalance(9999);
        accountRepository.saveAccount(account1);
        //System.out.println(account1);
    }
}
