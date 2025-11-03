package com.techmarket.service;

import com.techmarket.dto.TransferRequestDTO;
import com.techmarket.dto.TransferResponseDTO;
import com.techmarket.model.Account;
import com.techmarket.model.Transaction;
import com.techmarket.repository.AccountRepository;
import com.techmarket.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class TransferService {

    private final AccountRepository accountRepo;
    private final TransactionRepository txRepo;

    public TransferService(AccountRepository accountRepo, TransactionRepository txRepo) {
        this.accountRepo = accountRepo;
        this.txRepo = txRepo;
    }

    @Transactional
    public TransferResponseDTO transfer(TransferRequestDTO req) {
        TransferResponseDTO resp = new TransferResponseDTO();
        String opCode = UUID.randomUUID().toString();
        resp.setOperationCode(opCode);

        if (req.getAmount() == null || req.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            resp.setStatus("FAILED");
            resp.setMessage("Valor inválido.");
            return resp;
        }

        Optional<Account> fromOpt = accountRepo.findById(req.getFromAccountId());
        Optional<Account> toOpt = accountRepo.findById(req.getToAccountId());

        if (!fromOpt.isPresent()) {
            resp.setStatus("FAILED");
            resp.setMessage("Conta de origem não encontrada.");
            return resp;
        }
        if (!toOpt.isPresent()) {
            resp.setStatus("FAILED");
            resp.setMessage("Conta de destino não encontrada.");
            return resp;
        }

        Account from = fromOpt.get();
        Account to = toOpt.get();

        // Idempotency check (basic): if idempotencyKey provided, check existing transaction with same operation code stored in transaction table via operationCode == idempotencyKey
        if (req.getIdempotencyKey() != null && !req.getIdempotencyKey().isEmpty()) {
            Optional<Transaction> prior = txRepo.findByOperationCode(req.getIdempotencyKey());
            if (prior.isPresent()) {
                resp.setOperationCode(prior.get().getOperationCode());
                resp.setStatus(prior.get().getStatus());
                resp.setMessage("Requisição idempotente - operação previamente registrada.");
                return resp;
            } else {
                // use provided key as operation code
                opCode = req.getIdempotencyKey();
                resp.setOperationCode(opCode);
            }
        }

        // Validação de saldo
        if (from.getBalance().compareTo(req.getAmount()) < 0) {
            resp.setStatus("FAILED");
            resp.setMessage("Saldo insuficiente.");
            // registra tentativa com status FAILED
            Transaction t = new Transaction();
            t.setOperationCode(opCode);
            t.setFromAccountId(from.getId());
            t.setToAccountId(to.getId());
            t.setAmount(req.getAmount());
            t.setCreatedAt(LocalDateTime.now());
            t.setStatus("FAILED_INSUFFICIENT_FUNDS");
            txRepo.save(t);
            return resp;
        }

        // Debita e credita
        from.setBalance(from.getBalance().subtract(req.getAmount()));
        to.setBalance(to.getBalance().add(req.getAmount()));
        accountRepo.save(from);
        accountRepo.save(to);

        // Registra transação
        Transaction tx = new Transaction();
        tx.setOperationCode(opCode);
        tx.setFromAccountId(from.getId());
        tx.setToAccountId(to.getId());
        tx.setAmount(req.getAmount());
        tx.setCreatedAt(LocalDateTime.now());
        tx.setStatus("COMPLETED");
        txRepo.save(tx);

        resp.setStatus("COMPLETED");
        resp.setMessage("Transferência realizada com sucesso.");
        return resp;
    }
}
