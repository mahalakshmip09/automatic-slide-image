package com.jaisrie.marketing.service;

import com.jaisrie.marketing.dto.CustomerRequest;
import com.jaisrie.marketing.model.Customer;
import com.jaisrie.marketing.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor   // Lombok: generates constructor for final fields (dependency injection)
public class CustomerService {

    private final CustomerRepository customerRepository;

    /**
     * Converts the incoming form DTO into a Customer entity and saves it.
     */
    public Customer saveCustomer(CustomerRequest request) {
        Customer customer = new Customer();
        customer.setName(request.getName().trim());
        customer.setMobileNumber(request.getMobileNumber().trim());
        customer.setEmail(request.getEmail() != null ? request.getEmail().trim() : null);
        customer.setServiceRequired(request.getServiceRequired());
        customer.setMessage(request.getMessage());

        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
    }

    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }
}
