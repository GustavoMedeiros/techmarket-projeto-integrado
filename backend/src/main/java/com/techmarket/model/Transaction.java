package com.techmarket.model;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "operation_code", nullable = false, unique = true)
    private String operationCode;

    @Column(name = "from_account_id")
    private Long fromAccountId;

    @Column(name = "to_account_id")
    private Long toAccountId;

    @Column(precision=18, scale=2)
    private BigDecimal amount;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(length=32)
    private String status;

    public Transaction(){}

    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }

    public String getOperationCode(){ return operationCode; }
    public void setOperationCode(String operationCode){ this.operationCode = operationCode; }

    public Long getFromAccountId(){ return fromAccountId; }
    public void setFromAccountId(Long fromAccountId){ this.fromAccountId = fromAccountId; }

    public Long getToAccountId(){ return toAccountId; }
    public void setToAccountId(Long toAccountId){ this.toAccountId = toAccountId; }

    public BigDecimal getAmount(){ return amount; }
    public void setAmount(BigDecimal amount){ this.amount = amount; }

    public LocalDateTime getCreatedAt(){ return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt){ this.createdAt = createdAt; }

    public String getStatus(){ return status; }
    public void setStatus(String status){ this.status = status; }
}
