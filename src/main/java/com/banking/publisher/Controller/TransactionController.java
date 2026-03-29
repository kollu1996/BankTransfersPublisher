package com.banking.publisher.Controller;


import com.banking.publisher.DTO.Transaction;

import com.banking.publisher.Service.TransactionPublisherService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.UUID;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionPublisherService publisherService;

    public TransactionController(TransactionPublisherService publisherService) {
        this.publisherService = publisherService;
    }

    @PostMapping
    public String createTransaction(
            @RequestBody Transaction transaction) {

        String messageId = publisherService.publish(transaction);
        return "Transaction queued. Pub/Sub messageId=" + messageId;
    }
}