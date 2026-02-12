package com.fraud.app.detection.service;

import com.fraud.app.common.model.FraudAlert;
import com.fraud.app.common.model.TransactionEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@Slf4j
public class FraudDetectionListener {

    @KafkaListener(topics = "transactions", groupId = "fraud-group")
    public void listen(TransactionEvent event) {
        log.info("Received transaction: {}", event);

        // Simple Rule: High Value Transaction
        if (event.getAmount().compareTo(new BigDecimal("10000")) > 0) {
            FraudAlert alert = FraudAlert.builder()
                    .alertId(UUID.randomUUID().toString())
                    .transactionId(event.getTransactionId())
                    .ruleViolated("HIGH_VALUE_TRANSACTION")
                    .severity("HIGH")
                    .alertTimestamp(LocalDateTime.now())
                    .isBlocked(true)
                    .build();
            
            log.warn("FRAUD DETECTED: {}", alert);
            // TODO: Persist alert to DB and Publish to Dashboard Topic
        }
    }
}
