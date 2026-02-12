package com.fraud.app.simulation.service;

import com.fraud.app.common.model.TransactionEvent;
import com.github.javafaker.Faker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class TransactionGenerator {

    private final KafkaTemplate<String, TransactionEvent> kafkaTemplate;
    private final Faker faker = new Faker();
    private boolean simulationRunning = false;
    private static final String TOPIC = "transactions";

    public void start() {
        this.simulationRunning = true;
        log.info("Simulation Started");
    }

    public void stop() {
        this.simulationRunning = false;
        log.info("Simulation Stopped");
    }

    @Scheduled(fixedRate = 1000)
    public void generateTransaction() {
        if (!simulationRunning) return;

        TransactionEvent event = TransactionEvent.builder()
                .transactionId(UUID.randomUUID().toString())
                .accountId(faker.finance().iban())
                .amount(new BigDecimal(faker.commerce().price().replace(",", ".")))
                .currency(faker.currency().code())
                .timestamp(LocalDateTime.now())
                .type("PAYMENT")
                .merchantId(faker.company().name())
                .geoLocation(faker.address().latitude() + "," + faker.address().longitude())
                .ipAddress(faker.internet().ipV4Address())
                .deviceId(UUID.randomUUID().toString())
                .build();
        
        // In a real scenario, we would inject specific fraud patterns here
        
        kafkaTemplate.send(TOPIC, event.getAccountId(), event);
        log.info("Generated: {}", event);
    }
}
