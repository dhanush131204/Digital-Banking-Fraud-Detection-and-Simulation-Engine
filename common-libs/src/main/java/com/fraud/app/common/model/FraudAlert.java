package com.fraud.app.common.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FraudAlert {
    private String alertId; // UUID
    private String transactionId;
    private String ruleViolated;
    private String severity; // LOW, MEDIUM, CRITICAL
    private LocalDateTime alertTimestamp;
    private boolean isBlocked;
}
