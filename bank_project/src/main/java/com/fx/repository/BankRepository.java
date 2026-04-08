package com.fx.repository;

import com.fx.entity.BankAccount;
import com.fx.entity.UserAccount;
import com.fx.properties.TransferProperties;
import com.fx.util.TransactionHelper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import java.rmi.NoSuchObjectException;

@Repository
@RequiredArgsConstructor
public class BankRepository {

    private final SessionFactory sessionFactory;
    private final TransactionHelper transactionHelper;
    private final UserRepository userRepository;
    private final TransferProperties transferProperties;

    public BankAccount createBankAccount(UserAccount user) throws NoSuchObjectException {
        var bankAccount = new BankAccount();
        bankAccount.setUserAccount(user);
        if(!user.getDepositTaken()){
            user.setDepositTaken(true);
            bankAccount.setMoneyAmount(transferProperties.getDefaultAmount());
        }
        return transactionHelper.executeTransaction(session -> {
            session.persist(bankAccount);
            session.merge(user);
            return bankAccount;
        });
    }

    public boolean transferMoney(BankAccount bankFrom, BankAccount bankTo, Integer amountMoney) {
        try (var session = sessionFactory.openSession()) {
            session.beginTransaction();

            var am1 = bankFrom.getMoneyAmount();
            if (am1 < amountMoney) {
                throw new RuntimeException("No such money :(");
            }
            bankFrom.setMoneyAmount(am1 - amountMoney);
            var am2 = bankTo.getMoneyAmount();
            bankTo.setMoneyAmount(am2 + amountMoney);

            session.merge(bankTo);
            session.merge(bankFrom);

            session.getTransaction().commit();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}
