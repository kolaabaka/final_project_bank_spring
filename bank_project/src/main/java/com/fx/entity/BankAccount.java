package com.fx.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "bank_account")
@Getter
@Setter
@NoArgsConstructor
public class BankAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "money_amount", nullable = false)
    public Integer moneyAmount = 0;

    @ManyToOne// should use cascade
    @JoinColumn(name = "user_account_id")
    public UserAccount userAccount;
}
