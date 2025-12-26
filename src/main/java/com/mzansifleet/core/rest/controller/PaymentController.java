package com.mzansifleet.core.rest.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mzansifleet.core.domain.Payment;
import com.mzansifleet.core.mapper.PaymentMapper;
import com.mzansifleet.core.rest.dto.PaymentRequest;
import com.mzansifleet.core.rest.dto.PaymentResponse;
import com.mzansifleet.core.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/payments/v1")
public class PaymentController {

    private final PaymentService paymentService;
    private final PaymentMapper paymentMapper;
    private final ObjectMapper objectMapper; // for logging the response as JSON instead of the default toString() of the objects.

    @GetMapping("transactions/{transactionId}")
    public ResponseEntity<PaymentResponse> getPayment(@PathVariable String transactionId) throws JsonProcessingException {
        // 1. call service (which returns domain object)
        Payment payment = paymentService.getPayment(transactionId);

        // 2. convert domain response to DTO response
        PaymentResponse response = paymentMapper.mapDomainToResponse(payment);

        log.info("Transaction response >> {}", objectMapper.writeValueAsString(response));

        // 3. return response
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("accounts/{accountNumber}")
    public ResponseEntity<List<PaymentResponse>> getPayments(@PathVariable String accountNumber,
                                                             @RequestParam(required = false) String status) throws JsonProcessingException {

        // 1. call service (which returns domain object)
        List<Payment> payments = paymentService.getPaymentsForCustomerAccount(accountNumber, status);

        // 2. convert domain response to DTO response
        List<PaymentResponse> responseList = payments.stream()
                .map(paymentMapper::mapDomainToResponse)
                .collect(Collectors.toList());

        log.info("Account payments list response>> {}", objectMapper.writeValueAsString(responseList));

        // 3. return response
        return new ResponseEntity<>(responseList, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<PaymentResponse> createPayment(@RequestBody @Valid PaymentRequest request) {

        // 1. call service (which returns domain object)

        // 2. convert domain response to DTO response

        // 3. return response
        return new ResponseEntity<>(null, HttpStatus.ACCEPTED);
    }

}
