package com.mzansifleet.core.rest.controller;

import com.mzansifleet.core.domain.Customer;
import com.mzansifleet.core.mapper.CustomerMapper;
import com.mzansifleet.core.rest.dto.CustomerRequest;
import com.mzansifleet.core.rest.dto.CustomerResponse;
import com.mzansifleet.core.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/customers/v1")
public class CustomerController {

    private final CustomerService customerService;
    private final CustomerMapper customerMapper;

    public CustomerController(CustomerService customerService, CustomerMapper customerMapper) {
        this.customerService = customerService;
        this.customerMapper = customerMapper;
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> getCustomer(@PathVariable String id){
        //1. call service
        Customer customer = customerService.getCustomer(id);

        //2. convert response to DTO
        CustomerResponse response = customerMapper.mapDomainToResponse(customer);

        //3. return response
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<CustomerResponse>> getCustomers(){
        //1. call service
        List<Customer> customers = customerService.getCustomers();

        //2. convert response to DTO
        List<CustomerResponse> customersResponse = new ArrayList<>();
        customers.forEach( customer -> {
            CustomerResponse customerResponse = customerMapper.mapDomainToResponse(customer);
            customersResponse.add(customerResponse);
        });

        //3. return response
        return new ResponseEntity<>(customersResponse, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<CustomerResponse> createCustomer(@RequestBody @Valid CustomerRequest request) {
        //1. call service
        Customer customer = customerService.createCustomer(request);

        //2. convert response to DTO
        CustomerResponse response = customerMapper.mapDomainToResponse(customer);

        //3. return response
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponse> updateCustomer(@PathVariable String id, @Valid CustomerRequest request){
        //1. call service
        Customer customer = customerService.updateCustomer(id, request);

        //2. convert response to DTO
        CustomerResponse response = customerMapper.mapDomainToResponse(customer);

        //3. return response
        return new ResponseEntity<>(response, HttpStatus.ACCEPTED);
    }

}
