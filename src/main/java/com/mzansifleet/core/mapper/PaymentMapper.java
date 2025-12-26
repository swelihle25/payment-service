package com.mzansifleet.core.mapper;

import com.mzansifleet.core.dao.entity.PaymentEntity;
import com.mzansifleet.core.domain.Payment;
import com.mzansifleet.core.rest.dto.PaymentResponse;
import org.springframework.stereotype.Component;

@Component
public class PaymentMapper {
    public Payment mapEntityToDomain(PaymentEntity paymentEntity) {

        return Payment.builder()
                .sourceAccountNumber(paymentEntity.getSourceAccount())
                .destinationAccountNumber(paymentEntity.getDestinationAccount())
                .sourceBankName(paymentEntity.getSourceBankName())
                .destinationBankName(paymentEntity.getDestinationBankName())
                .status(paymentEntity.getStatus())
                .beneficiaryName(paymentEntity.getBeneficiaryName())
                .amount(paymentEntity.getAmount())
                .currency(paymentEntity.getCurrency())
                .transactionType(paymentEntity.getTransactionType())
                .description(paymentEntity.getDescription())
                .transactionReference(paymentEntity.getTransactionReference())
                .requestedAt(paymentEntity.getInsertDateTime())
                .initiatedBy(paymentEntity.getInitiatedBy())
                .build();

    }

    public PaymentResponse mapDomainToResponse(Payment payment) {
        return PaymentResponse.builder()
                .sourceAccountNumber(payment.getSourceAccountNumber())
                .destinationAccountNumber(payment.getDestinationAccountNumber())
                .sourceBankName(payment.getSourceBankName())
                .destinationBankName(payment.getDestinationBankName())
                .status(payment.getStatus())
                .beneficiaryName(payment.getBeneficiaryName())
                .amount(payment.getAmount())
                .currency(payment.getCurrency())
                .transactionType(payment.getTransactionType())
                .description(payment.getDescription())
                .transactionReference(payment.getTransactionReference())
                .requestedAt(payment.getRequestedAt())
                .initiatedBy(payment.getInitiatedBy())
                .build();
    }
}
