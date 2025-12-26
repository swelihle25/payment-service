package com.mzansifleet.core.rest.dto;

import lombok.Data;

import javax.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class PaymentRequest {

    // ----------------------------
    // Account Information
    // ----------------------------
    @NotBlank(message = "Source account number is mandatory")
    private String sourceAccountNumber;

    @NotBlank(message = "Destination account number is mandatory")
    private String destinationAccountNumber;

    @NotBlank(message = "Beneficiary name is mandatory")
    private String beneficiaryName;

    // ----------------------------
    // Payment Details
    // ----------------------------
    @NotNull(message = "Please enter the amount to be paid")
    @Positive(message = "Amount must be greater than 0")
    @Digits(integer = 15, fraction = 2, message = "Amount format is invalid")
    private BigDecimal amount;

    @NotBlank(message = "Currency is mandatory")
    @Pattern(regexp = "^[A-Z]{3}$", message = "Currency must be a 3-letter ISO code")
    private String currency; // e.g., USD, ZAR

    @NotBlank(message = "Transaction type is mandatory")
    private String transactionType; // e.g., IMPS, SWIFT, ACH, CARD

    private String description; // Optional user or invoice reference

    @NotBlank(message = "Transaction reference is mandatory")
    private String transactionReference; // For idempotency / unique tracking

    // ----------------------------
    // Security / Authorization
    // ----------------------------
//    @NotBlank(message = "Authorization token is mandatory")
//    private String authToken; // Could be OTP, digital signature, or session token

    // ----------------------------
    // Optional / Audit Fields
    // ----------------------------
    private LocalDateTime requestedAt;
    private String initiatedBy; // User ID or system initiating the payment

}
