package com.fraud.app.common.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionEvent {
    private String transactionId;
    private String accountId;
    private BigDecimal amount;
    private String currency;
    private LocalDateTime timestamp;
    private String type; // PAYMENT, TRANSFER, etc
    private String merchantId;
    private String geoLocation; // "Lat,Lon"
    private String ipAddress;
    private String deviceId;
}
