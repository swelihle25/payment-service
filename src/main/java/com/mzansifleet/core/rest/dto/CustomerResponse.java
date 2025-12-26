package com.mzansifleet.core.rest.dto;

import java.util.List;

public class CustomerResponse {

    private String idNumber;
    private String name;
    private String surname;
    private String cellNumber;
    private String email;
    private List<BankAccountResponse> bankAccountResponse;

    public String getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(String idNumber) {
        this.idNumber = idNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getCellNumber() {
        return cellNumber;
    }

    public void setCellNumber(String cellNumber) {
        this.cellNumber = cellNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<BankAccountResponse> getBankAccountResponse() {
        return bankAccountResponse;
    }

    public void setBankAccountResponse(List<BankAccountResponse> bankAccountResponse) {
        this.bankAccountResponse = bankAccountResponse;
    }
}

