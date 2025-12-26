package com.mzansifleet.core.messaging.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DisputeCreatedEvent implements Serializable {

    private Long disputeId;
    private String transactionReference;
    private String accountNumber;
    private String reason;
    private String status;

}

