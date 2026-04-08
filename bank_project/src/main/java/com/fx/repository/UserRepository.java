package com.fx.repository;

import com.fx.entity.UserAccount;
import com.fx.util.TransactionHelper;
import lombok.RequiredArgsConstructor;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UserRepository {

    private final SessionFactory sessionFactory;
    private final TransactionHelper transactionHelper;

    public UserAccount saveUserAccount(UserAccount userAccount){
        return transactionHelper.executeTransaction(session -> {
            session.persist(userAccount);
            return userAccount;
        });
    }

    public Optional<UserAccount> findById(Long id){
        try(var session = sessionFactory.openSession()){
            session.beginTransaction();
            return Optional.ofNullable(session.createQuery("""
                SELECT u FROM UserAccount u
                left join fetch u.bankAccounts b
                WHERE u.idAccount = :id
                """, UserAccount.class)
                .setParameter("id", id)
                .getSingleResult());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    public List<UserAccount> findAll(){
        try(var session = sessionFactory.openSession()){
            var userAccountList = session.createQuery("SELECT u FROM UserAccount u", UserAccount.class).list();
            return userAccountList;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Collections.emptyList();
    }
}
