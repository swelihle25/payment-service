package com.mzansifleet.core.domain;

import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Value
@Builder
public class Payment {

    String sourceAccountNumber;
    String destinationAccountNumber;
    String sourceBankName; //from account table
    String destinationBankName; //from account table
    String status;
    String beneficiaryName;
    BigDecimal amount;
    String currency;
    String transactionType;
    String description;
    String transactionReference;
    LocalDateTime requestedAt;
    String initiatedBy;

}
