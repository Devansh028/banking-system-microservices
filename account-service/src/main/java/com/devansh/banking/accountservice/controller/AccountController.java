package com.devansh.banking.accountservice.controller;

import com.devansh.banking.accountservice.dto.AccountRequestDTO;
import com.devansh.banking.accountservice.dto.AccountResponseDTO;
import com.devansh.banking.accountservice.service.AccountService;
import com.devansh.banking.accountservice.dto.AccountUpdateRequestDTO;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<AccountResponseDTO> createAccount(
            @Valid @RequestBody AccountRequestDTO request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.createAccount(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponseDTO> getAccount(@PathVariable Long id) {
        return ResponseEntity.ok(service.getAccount(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccountResponseDTO> updateAccount(
            @PathVariable Long id,
            @Valid @RequestBody AccountUpdateRequestDTO request) {

        return ResponseEntity.ok(service.updateAccount(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccount(@PathVariable Long id) {
        service.deleteAccount(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<AccountResponseDTO>> getAllAccounts() {
        return ResponseEntity.ok(service.getAllAccounts());
    }

    // 🔹 INTERNAL APIs (used by Transaction Service)

    @PostMapping("/{id}/deposit")
    public ResponseEntity<Void> deposit(
            @PathVariable Long id,
            @RequestParam @jakarta.validation.constraints.Positive Double amount) {

        service.deposit(id, amount);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/withdraw")
    public ResponseEntity<Void> withdraw(
            @PathVariable Long id,
            @RequestParam @jakarta.validation.constraints.Positive Double amount) {

        service.withdraw(id, amount);
        return ResponseEntity.ok().build();
    }
}
