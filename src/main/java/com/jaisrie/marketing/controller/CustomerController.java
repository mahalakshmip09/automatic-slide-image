package com.jaisrie.marketing.controller;

import com.jaisrie.marketing.dto.CustomerRequest;
import com.jaisrie.marketing.model.Customer;
import com.jaisrie.marketing.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST API consumed by the "Send Us a Message" form on jaisriemarketing.shop
 *
 * Endpoints:
 *   POST   /api/customers        -> save a new enquiry (called by the website form)
 *   GET    /api/customers        -> list all enquiries (for an admin dashboard)
 *   GET    /api/customers/{id}   -> get one enquiry
 *   DELETE /api/customers/{id}   -> delete one enquiry
 */
@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@CrossOrigin(origins = {
        "https://www.jaisriemarketing.shop",
        "https://jaisriemarketing.shop"
})
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<?> createCustomer(@Valid @RequestBody CustomerRequest request) {
        Customer saved = customerService.saveCustomer(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                Map.of(
                        "success", true,
                        "message", "Thank you! We'll call you within 24 hours.",
                        "id", saved.getId()
                )
        );
    }

    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomer(@PathVariable Long id) {
        return ResponseEntity.ok(customerService.getCustomerById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
        return ResponseEntity.ok(Map.of("success", true, "message", "Deleted successfully"));
    }
}
