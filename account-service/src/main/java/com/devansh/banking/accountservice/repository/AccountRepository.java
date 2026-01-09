package com.devansh.banking.accountservice.repository;

import com.devansh.banking.accountservice.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account,Long> {
}
