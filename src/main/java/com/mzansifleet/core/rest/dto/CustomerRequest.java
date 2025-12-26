package com.mzansifleet.core.rest.dto;

import javax.validation.Valid;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import java.util.List;

public class CustomerRequest {

    @NotBlank(message = "ID number is mandatory")
    @Pattern(regexp = "\\d{13}", message = "ID number must be exactly 13 digits")
    private String idNumber;

    @NotBlank(message = "Name is mandatory")
    private String name;

    @NotBlank(message = "Surname number is mandatory")
    private String surname;

    @NotBlank(message = "Cell number is mandatory")
    @Pattern(regexp = "^(?:\\+27|0)[6-8][0-9]{8}$", message = "Invalid South African cell number format")
    private String cellNumber;

    @NotBlank(message = "Email is mandatory")
    @Email(message = "Invalid email address format")
    private String email;

    @Valid
    private List<BankAccountRequest> bankAccountRequest;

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

    public @Valid List<BankAccountRequest> getBankAccountRequest() {
        return bankAccountRequest;
    }


    public void setBankAccountRequest(List<BankAccountRequest> bankAccountRequest) {
        this.bankAccountRequest = bankAccountRequest;
    }
}
