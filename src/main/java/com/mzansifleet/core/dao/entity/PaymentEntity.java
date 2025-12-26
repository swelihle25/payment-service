package com.mzansifleet.core.dao.entity;

import lombok.Data;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "payment")
public class PaymentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "status")
    private String status;

    @Column(name = "amount")
    private BigDecimal amount;

    @Column(name = "currency")
    private String currency;

    @Column(name = "source_account")
    private String sourceAccount;

    @Column(name = "destination_account")
    private String destinationAccount;

    @Column(name = "source_bank_name")
    private String sourceBankName;

    @Column(name = "destination_bank_name")
    private String destinationBankName;

    @Column(name = "beneficiary_name")
    private String beneficiaryName;

    @Column(name = "transaction_type")
    private String transactionType;

    @Column(name = "description")
    private String description;

    @Column(name = "transaction_reference")
    private String transactionReference;

    @Column(name = "initiated_by")
    private String initiatedBy;

    @Column(name = "insert_date_time")
    private LocalDateTime insertDateTime;

    @Column(name = "maintain_date_time")
    private LocalDateTime maintainDateTime;

}
