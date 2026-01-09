package com.devansh.banking.transactionservice.exception;

public class AccountServiceException extends RuntimeException {
    public AccountServiceException(String message){
        super(message);
    }
}
