package com.mzansifleet.core.rest.dto;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Builder
public class PaymentResponse {

    String sourceAccountNumber;
    String destinationAccountNumber;
    String sourceBankName;
    String destinationBankName;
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
