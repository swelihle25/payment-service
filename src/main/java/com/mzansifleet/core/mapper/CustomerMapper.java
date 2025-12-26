package com.mzansifleet.core.mapper;

import com.mzansifleet.core.dao.entity.Account;
import com.mzansifleet.core.dao.entity.Member;
import com.mzansifleet.core.domain.BankAccount;
import com.mzansifleet.core.domain.Customer;
import com.mzansifleet.core.rest.dto.BankAccountResponse;
import com.mzansifleet.core.rest.dto.CustomerRequest;
import com.mzansifleet.core.rest.dto.CustomerResponse;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CustomerMapper {

    public Customer mapRequestToDomain(CustomerRequest request){
        List<BankAccount> bankAccounts = new ArrayList<>();
        if (!request.getBankAccountRequest().isEmpty()){
            request.getBankAccountRequest().forEach(
                    bankAccount ->{
                        BankAccount bankAccountTemp = new BankAccount();
                        bankAccountTemp.setAccountNumber(bankAccount.getAccountNumber());
                        bankAccountTemp.setAccountType(bankAccount.getAccountType());
                        bankAccountTemp.setBankName(bankAccount.getBankName());
                        bankAccountTemp.setBalance(bankAccount.getBalance());
                        bankAccounts.add(bankAccountTemp);
                    }
            );
        }

        return Customer.builder()
                .setIdNumber(request.getIdNumber())
                .setName(request.getName())
                .setSurname(request.getSurname())
                .setCellNumber(request.getCellNumber())
                .setEmail(request.getEmail())
                .setBankAccount(bankAccounts)
                .build();
    }

    public Member mapDomainToEntity(Customer customer){
        Member member = new Member();
        member.setIdNumber(customer.getIdNumber());
        member.setName(customer.getName());
        member.setSurname(customer.getSurname());
        member.setCellNumber(customer.getCellNumber());
        member.setEmail(customer.getEmail());

        List<Account> bankAccounts = new ArrayList<>();
        if (!customer.getBankAccounts().isEmpty()){
            customer.getBankAccounts().forEach(
                    bankAccount -> {
                        Account account = new Account();
                        account.setAccountNumber(bankAccount.getAccountNumber());
                        account.setAccountType(bankAccount.getAccountType());
                        account.setBankName(bankAccount.getBankName());
                        account.setBalance(bankAccount.getBalance());
                        bankAccounts.add(account);
                    }
            );
        }

        member.setBankAccounts(bankAccounts);

        return member;
    }

    public Customer mapEntityToDomain(Member member) {

        List<BankAccount> bankAccounts =  new ArrayList<>();
        if (!member.getBankAccounts().isEmpty()){
            member.getBankAccounts().forEach(
                    bankAccount ->{
                        BankAccount tempBankAccount = new BankAccount();
                        tempBankAccount.setAccountNumber(bankAccount.getAccountNumber());
                        tempBankAccount.setAccountType(bankAccount.getAccountType());
                        tempBankAccount.setBankName(bankAccount.getBankName());
                        tempBankAccount.setBalance(bankAccount.getBalance());
                        bankAccounts.add(tempBankAccount);
                    }
            );
        }

        return Customer.builder()
                .setIdNumber(member.getIdNumber())
                .setName(member.getName())
                .setSurname(member.getSurname())
                .setCellNumber(member.getCellNumber())
                .setEmail(member.getEmail())
                .setBankAccount(bankAccounts)
                .build();
    }

    public CustomerResponse mapDomainToResponse(Customer customer) {
        CustomerResponse response = new CustomerResponse();
        response.setIdNumber(customer.getIdNumber());
        response.setName(customer.getName());
        response.setSurname(customer.getSurname());
        response.setCellNumber(customer.getCellNumber());
        response.setEmail(customer.getEmail());

        List<BankAccountResponse> bankAccountResponse = new ArrayList<>();

        if (!customer.getBankAccounts().isEmpty()){
            customer.getBankAccounts().forEach(
                    bankAccount -> {
                        BankAccountResponse tempBankAccount = new BankAccountResponse();
                        tempBankAccount.setAccountNumber(bankAccount.getAccountNumber());
                        tempBankAccount.setAccountType(bankAccount.getAccountType());
                        tempBankAccount.setBankName(bankAccount.getBankName());
                        tempBankAccount.setBalance(bankAccount.getBalance());
                        bankAccountResponse.add(tempBankAccount);
                    }
            );
        }

        response.setBankAccountResponse(bankAccountResponse);

        return response;
    }
}
