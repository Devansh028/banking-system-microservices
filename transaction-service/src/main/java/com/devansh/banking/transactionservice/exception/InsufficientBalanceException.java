package com.devansh.banking.transactionservice.exception;

public class InsufficientBalanceException  extends RuntimeException{
    public InsufficientBalanceException(String message){
        super(message);

    }
}
