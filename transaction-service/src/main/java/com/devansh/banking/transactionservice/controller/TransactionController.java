package com.devansh.banking.transactionservice.controller;

import com.devansh.banking.transactionservice.dto.TransactionRequestDTO;
import com.devansh.banking.transactionservice.dto.TransactionResponseDTO;
import com.devansh.banking.transactionservice.dto.TransferRequestDTO;
import com.devansh.banking.transactionservice.service.TransactionService;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping("/deposit")
    public ResponseEntity<TransactionResponseDTO> deposit(
            @Valid @RequestBody TransactionRequestDTO req) {
        return ResponseEntity.ok(service.deposit(req));
    }

    @PostMapping("/withdraw")
    public ResponseEntity<TransactionResponseDTO> withdraw(
            @Valid @RequestBody TransactionRequestDTO req) {
        return ResponseEntity.ok(service.withdraw(req));
    }

    @GetMapping("/account/{accountId}")
    public ResponseEntity<List<TransactionResponseDTO>> history(
            @PathVariable Long accountId) {
        return ResponseEntity.ok(service.history(accountId));
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(
            @Valid @RequestBody TransferRequestDTO request) {

        service.transfer(request);
        return ResponseEntity.ok("Transfer successful");
    }
}
