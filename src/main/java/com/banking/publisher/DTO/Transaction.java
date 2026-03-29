package com.banking.publisher.DTO;

import com.banking.publisher.DTO.TransactionType;

import java.math.BigDecimal;

public record Transaction(String accountNumber, BigDecimal amount, TransactionType type) {
}
