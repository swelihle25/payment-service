package com.mzansifleet.core.dao.repository;

import com.mzansifleet.core.domain.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerDAO {

    Customer createCustomer(Customer customer);

    Optional<Customer> getCustomer(String id);

    Customer updateCustomer(String id, Customer customer);

    List<Customer> getCustomers();
}
