package com.fx.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "user_account")
@Getter
@Setter
@NoArgsConstructor
public class UserAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_account")
    private Long idAccount;

    @Column(name = "login")
    private String login;

    @Column(name = "deposit_taken")
    private Boolean depositTaken = false;

    @OneToMany(mappedBy = "userAccount", fetch = FetchType.EAGER)
    private List<BankAccount> bankAccounts;
}
