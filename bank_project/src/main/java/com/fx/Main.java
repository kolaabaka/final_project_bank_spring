package com.fx;


import com.fx.entity.UserAccount;
import com.fx.repository.BankRepository;
import com.fx.repository.UserRepository;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.rmi.NoSuchObjectException;

public class Main
{
    public static void main( String[] args )
    {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("com.fx");
        var u1 = new UserAccount();
        u1.setLogin("User ONE");

        var u2 = new UserAccount();
        u2.setLogin("User TWO");

        var userRepo = context.getBean(UserRepository.class);
        var us1 = userRepo.saveUserAccount(u1);
        var us2 = userRepo.saveUserAccount(u2);

        var bankRepo = context.getBean(BankRepository.class);
        try {
            var ba = bankRepo.createBankAccount(us1);
            System.out.println(ba);
        } catch (NoSuchObjectException e) {
            System.out.println(e.getMessage());
        }
        try {
            var ba = bankRepo.createBankAccount(us2);
            System.out.println(ba);
        } catch (NoSuchObjectException e) {
            System.out.println(e.getMessage());
        }

        var b1 = userRepo.findById(1L).get().getBankAccounts().get(0);
        var b2 = userRepo.findById(2L).get().getBankAccounts().get(0);

        try {
            bankRepo.transferMoney(b1, b2, 400);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}
