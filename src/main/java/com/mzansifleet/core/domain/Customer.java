package com.mzansifleet.core.domain;

import java.util.List;

public class Customer {

    private String idNumber;
    private String name;
    private String surname;
    private String cellNumber;
    private String email;
    private List<BankAccount> bankAccounts;

    //set up builder pattern
    public Customer(Builder builder) {
        this.idNumber = builder.idNumber;
        this.name = builder.name;
        this.surname = builder.surname;
        this.cellNumber = builder.cellNumber;
        this.email = builder.email;
        this.bankAccounts = builder.bankAccount;
    }

    public static class Builder {
        private String idNumber;
        private String name;
        private String surname;
        private String cellNumber;
        private String email;
        private List<BankAccount> bankAccount;

        public Builder setIdNumber(String idNumber) {
            this.idNumber = idNumber;
            return this;
        }

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setSurname(String surname) {
            this.surname = surname;
            return this;
        }

        public Builder setCellNumber(String cellNumber) {
            this.cellNumber = cellNumber;
            return this;
        }

        public Builder setEmail(String email) {
            this.email = email;
            return this;
        }

        public Builder setBankAccount(List<BankAccount> bankAccount){
            this.bankAccount = bankAccount;
            return this;
        }

        public Customer build() {
            return new Customer(this);
        }
    }

    public static Builder builder(){
        return new Builder();
    }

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

    public List<BankAccount> getBankAccounts() {
        return bankAccounts;
    }

    public void setBankAccounts(List<BankAccount> bankAccounts) {
        this.bankAccounts = bankAccounts;
    }
}
