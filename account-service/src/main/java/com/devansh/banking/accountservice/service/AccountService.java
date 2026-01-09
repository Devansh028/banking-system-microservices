package com.devansh.banking.accountservice.service;

import com.devansh.banking.accountservice.dto.AccountRequestDTO;
import com.devansh.banking.accountservice.dto.AccountResponseDTO;
import com.devansh.banking.accountservice.dto.AccountUpdateRequestDTO;
import com.devansh.banking.accountservice.exception.AccountNotFoundException;
import com.devansh.banking.accountservice.exception.InsufficientBalanceException;
import com.devansh.banking.accountservice.model.Account;
import com.devansh.banking.accountservice.repository.AccountRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountService {

    private final AccountRepository repository;

    public AccountService(AccountRepository repository) {
        this.repository = repository;
    }

    public AccountResponseDTO createAccount(AccountRequestDTO request) {
        Account account = new Account();
        account.setAccountNumber(request.getAccountNumber());
        account.setCustomerName(request.getCustomerName());
        account.setBalance(request.getBalance());

        return mapToResponse(repository.save(account));
    }

    public AccountResponseDTO getAccount(Long id) {
        Account account = repository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(id));
        return mapToResponse(account);
    }

    public AccountResponseDTO updateAccount(Long id, AccountUpdateRequestDTO request) {
        Account account = repository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(id));

        account.setCustomerName(request.getCustomerName());
        account.setBalance(request.getBalance());

        return mapToResponse(repository.save(account));
    }

    public void deleteAccount(Long id) {
        Account account = repository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(id));
        repository.delete(account);
    }

    public List<AccountResponseDTO> getAllAccounts() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private AccountResponseDTO mapToResponse(Account account) {
        AccountResponseDTO response = new AccountResponseDTO();
        response.setId(account.getId());
        response.setAccountNumber(account.getAccountNumber());
        response.setCustomerName(account.getCustomerName());
        response.setBalance(account.getBalance());
        return response;
    }

    // 🔹 Transaction-related operations

    @org.springframework.transaction.annotation.Transactional
    public void deposit(Long id, Double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        Account account = repository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(id));

        account.setBalance(account.getBalance() + amount);
        repository.save(account);
    }

    @org.springframework.transaction.annotation.Transactional
    public void withdraw(Long id, Double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be greater than zero");
        }

        Account account = repository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(id));

        if (account.getBalance() < amount) {
            throw new InsufficientBalanceException("Insufficient balance");
        }

        account.setBalance(account.getBalance() - amount);
        repository.save(account);
    }
}
