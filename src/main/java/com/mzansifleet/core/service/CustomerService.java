package com.mzansifleet.core.service;

import com.mzansifleet.core.dao.repository.CustomerDAO;
import com.mzansifleet.core.domain.Customer;
import com.mzansifleet.core.exception.RecordAlreadyExistsException;
import com.mzansifleet.core.exception.RecordNotFoundException;
import com.mzansifleet.core.mapper.CustomerMapper;
import com.mzansifleet.core.rest.dto.CustomerRequest;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.stereotype.Service;

import javax.persistence.PersistenceException;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerMapper customerMapper;
    private final CustomerDAO customerDAO;

    public CustomerService(CustomerMapper customerMapper, CustomerDAO customerDAO) {
        this.customerMapper = customerMapper;
        this.customerDAO = customerDAO;
    }

    public Customer getCustomer(String id){
        //1. call customer DAO
        Optional<Customer> customer = customerDAO.getCustomer(id);

        if (!customer.isPresent()){
            System.out.println("Customer not found");
            throw new RecordNotFoundException("Customer with id:" + id + " was not found");
        }

        //2. return customer
        return customer.get();
    }

    public List<Customer> getCustomers(){
        //1. call customer repo
        List<Customer> customers = customerDAO.getCustomers();

        //2. return customer
        return customers;
    }

    public Customer createCustomer(CustomerRequest request) {
        //1. convert customer to domain
        Customer customer = customerMapper.mapRequestToDomain(request);

        //2. call customer dao
        Customer customerResponse = null;
        try {
            customerResponse = customerDAO.createCustomer(customer);
        } catch (PersistenceException ex) {
            if (ex.getCause() instanceof ConstraintViolationException) {
                System.out.println("Member already exists!");
                throw new RecordAlreadyExistsException("Member with id:" +
                        customer.getIdNumber() + " OR account number(s) already exists, cannot have duplicated record");
            }
            System.out.println("A database error occurred!");
            throw ex;
        }

        //3. return customer
        return customerResponse;
    }

    public Customer updateCustomer(String id, CustomerRequest request){

        //1. convert customer to domain
        Customer customer = customerMapper.mapRequestToDomain(request);

        //2. call customer DAO
       Customer response = customerDAO.updateCustomer(id, customer);

        //3. return customer
        return response;
    }

}
