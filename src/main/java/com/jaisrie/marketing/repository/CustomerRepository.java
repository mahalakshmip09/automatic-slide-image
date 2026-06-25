package com.jaisrie.marketing.repository;

import com.jaisrie.marketing.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Spring Data JPA gives us save(), findAll(), findById(), deleteById()
 * for free — no SQL needed for basic operations.
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // Custom query: find all enquiries for a specific service type
    List<Customer> findByServiceRequired(String serviceRequired);

    // Custom query: find by mobile number (e.g. to check duplicates)
    List<Customer> findByMobileNumber(String mobileNumber);
}
