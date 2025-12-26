package com.mzansifleet.core.rest.dto;

import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;

public class BankAccountRequest {

    @NotBlank(message = "Account number is mandatory")
    private String accountNumber;

    @NotBlank(message = "Bank name is mandatory")
    private String bankName;

    private String accountType;

    private BigDecimal balance;

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
