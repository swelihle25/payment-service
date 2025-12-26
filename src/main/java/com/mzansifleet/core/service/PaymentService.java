package com.mzansifleet.core.service;

import com.mzansifleet.core.dao.entity.PaymentEntity;
import com.mzansifleet.core.dao.repository.PaymentDAO;
import com.mzansifleet.core.domain.Payment;
import com.mzansifleet.core.exception.RecordNotFoundException;
import com.mzansifleet.core.rest.dto.PaymentRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@RequiredArgsConstructor
@Service
public class PaymentService {

    private final PaymentDAO paymentDAO;

    public Payment createPayment(PaymentRequest request) {
        // 1. convert request DTO to request draft

        // 2. Validate customer

        // 3. Validate source account, does it exist and is associated with customer?

        /* 4. Create payment
              - validate source account balance > 0 and balance > amount
              - balance = balance - amount
              - get destination account balance, then balance = balance + amount
              - save (update) source and destination accounts, save payment record (PENDING)
              - on error rollback (ERROR)...SMS notification
              - on successful save (CREATED)...SMS notification
        */
        return null;
    }

    public Payment getPayment(String transactionId) {
        //validate customer + transactionId correspondence
        //1. call dao - catch not found exception
        Optional<Payment> payment = paymentDAO.getPayment(transactionId);
        if (!payment.isPresent()) {
            throw new RecordNotFoundException("Payment with id " + transactionId + " not found");
        }
        //2. return
        return payment.get();
    }

    public List<Payment> getPaymentsForCustomerAccount(String customerAccount, String status) {
        // validate customerId + accountNumber correspondence
        // call dao
        List<Payment> payments = paymentDAO.getPaymentsForCustomerAccount(customerAccount, status);
        //return payments
        return payments;
    }


    public void markTransactionAsDisputed(String transactionReference) {

        Optional<PaymentEntity> payment = paymentDAO.retrievePayment(transactionReference);
        PaymentEntity updatedPayment;

        if (payment.isPresent()) {
            updatedPayment = payment.get();
            updatedPayment.setStatus("DISPUTED");
            PaymentEntity returnedEntity = paymentDAO.updatePayment(updatedPayment);
            log.info("Payment updated to 'DISPUTED': Payment >> {}", returnedEntity);
        } else {
            log.info("Payment not found for reference: {}, cannot dispute transaction", transactionReference); //it sh
            //this should never happen, it will be a big problem that needs to be investigated on why the payment no longer exists
        }
    }
}
