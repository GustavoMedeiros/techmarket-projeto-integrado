package com.techmarket.dto;

import java.math.BigDecimal;

public class TransferRequestDTO {
    private Long fromAccountId;
    private Long toAccountId;
    private BigDecimal amount;
    private String idempotencyKey;

    public Long getFromAccountId(){ return fromAccountId; }
    public void setFromAccountId(Long fromAccountId){ this.fromAccountId = fromAccountId; }

    public Long getToAccountId(){ return toAccountId; }
    public void setToAccountId(Long toAccountId){ this.toAccountId = toAccountId; }

    public BigDecimal getAmount(){ return amount; }
    public void setAmount(BigDecimal amount){ this.amount = amount; }

    public String getIdempotencyKey(){ return idempotencyKey; }
    public void setIdempotencyKey(String idempotencyKey){ this.idempotencyKey = idempotencyKey; }
}
