package com.mzansifleet.core.dao.repository;

import com.mzansifleet.core.dao.entity.PaymentEntity;
import com.mzansifleet.core.domain.Payment;

import java.util.List;
import java.util.Optional;

public interface PaymentDAO {
    Optional<Payment> getPayment(String transactionId);

    List<Payment> getPaymentsForCustomerAccount(String customerAccount, String status);

    Optional<PaymentEntity> retrievePayment(String transactionReference);

    PaymentEntity updatePayment(PaymentEntity updatedPayment);
}
