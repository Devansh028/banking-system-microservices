package com.devansh.banking.transactionservice.service;

import com.devansh.banking.transactionservice.dto.TransactionRequestDTO;
import com.devansh.banking.transactionservice.dto.TransactionResponseDTO;
import com.devansh.banking.transactionservice.dto.TransferRequestDTO;
import com.devansh.banking.transactionservice.exception.AccountServiceException;
import com.devansh.banking.transactionservice.exception.InsufficientBalanceException;
import com.devansh.banking.transactionservice.model.Transaction;
import com.devansh.banking.transactionservice.model.TransactionType;
import com.devansh.banking.transactionservice.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionService {

    private final TransactionRepository repository;
    private final RestTemplate restTemplate;

    @Value("${account.service.url:http://localhost:8081}")
    private String accountServiceUrl;

    public TransactionService(TransactionRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    public TransactionResponseDTO deposit(TransactionRequestDTO req) {

        callAccountServiceDeposit(req.getAccountId(), req.getAmount());

        Transaction tx = new Transaction();
        tx.setAccountId(req.getAccountId());
        tx.setAmount(req.getAmount());
        tx.setType(TransactionType.CREDIT);

        return map(repository.save(tx));
    }

    public TransactionResponseDTO withdraw(TransactionRequestDTO req) {

        callAccountServiceWithdraw(req.getAccountId(), req.getAmount());

        Transaction tx = new Transaction();
        tx.setAccountId(req.getAccountId());
        tx.setAmount(req.getAmount());
        tx.setType(TransactionType.DEBIT);

        return map(repository.save(tx));
    }


    public List<TransactionResponseDTO> history(Long accountId) {
        return repository.findByAccountId(accountId)
                .stream()
                .map(this::map)
                .collect(Collectors.toList());
    }


    private void callAccountServiceDeposit(Long accountId, Double amount) {
        try {
            restTemplate.postForEntity(
                    accountServiceUrl + "/accounts/" + accountId + "/deposit?amount=" + amount,
                    null,
                    Void.class
            );
        } catch (Exception ex) {
            throw new AccountServiceException("Failed to deposit to account " + accountId);
        }
    }

    private void callAccountServiceWithdraw(Long accountId, Double amount) {
        try {
            restTemplate.postForEntity(
                    accountServiceUrl + "/accounts/" + accountId + "/withdraw?amount=" + amount,
                    null,
                    Void.class
            );
        } catch (Exception ex) {
            throw new InsufficientBalanceException(
                    "Insufficient balance or account not found for account " + accountId
            );
        }
    }

    private TransactionResponseDTO map(Transaction tx) {
        TransactionResponseDTO dto = new TransactionResponseDTO();
        dto.setId(tx.getId());
        dto.setAccountId(tx.getAccountId());
        dto.setAmount(tx.getAmount());
        dto.setType(tx.getType().name());
        dto.setCreatedAt(tx.getCreatedAt());
        return dto;
    }


    public void transfer(TransferRequestDTO req) {

        if (req.getFromAccountId().equals(req.getToAccountId())) {
            throw new IllegalArgumentException("Cannot transfer to same account");
        }


        callAccountServiceWithdraw(req.getFromAccountId(), req.getAmount());

        try {

            callAccountServiceDeposit(req.getToAccountId(), req.getAmount());
        } catch (Exception ex) {

            callAccountServiceDeposit(req.getFromAccountId(), req.getAmount());
            throw new AccountServiceException("Transfer failed, amount reverted");
        }

        Transaction debitTx = new Transaction();
        debitTx.setAccountId(req.getFromAccountId());
        debitTx.setAmount(req.getAmount());
        debitTx.setType(TransactionType.DEBIT);
        repository.save(debitTx);


        Transaction creditTx = new Transaction();
        creditTx.setAccountId(req.getToAccountId());
        creditTx.setAmount(req.getAmount());
        creditTx.setType(TransactionType.CREDIT);
        repository.save(creditTx);
    }

}
