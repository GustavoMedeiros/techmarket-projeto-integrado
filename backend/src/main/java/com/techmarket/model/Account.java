package com.techmarket.model;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "accounts")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, unique=true)
    private String cpf;

    @Column(nullable=false, precision=18, scale=2)
    private BigDecimal balance = BigDecimal.ZERO;

    public Account(){}

    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }

    public String getCpf(){ return cpf; }
    public void setCpf(String cpf){ this.cpf = cpf; }

    public BigDecimal getBalance(){ return balance; }
    public void setBalance(BigDecimal balance){ this.balance = balance; }
}
