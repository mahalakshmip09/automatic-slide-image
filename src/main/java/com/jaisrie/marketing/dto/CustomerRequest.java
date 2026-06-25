package com.jaisrie.marketing.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * Data sent FROM the website's contact form.
 * Validation annotations reject bad data before it ever reaches the database.
 */
@Data
public class CustomerRequest {

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must be under 100 characters")
    private String name;

    @NotBlank(message = "Mobile number is required")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Enter a valid 10-digit Indian mobile number")
    private String mobileNumber;

    @Email(message = "Enter a valid email address")
    private String email; // optional field on the form

    private String serviceRequired;

    @Size(max = 2000, message = "Message must be under 2000 characters")
    private String message;
}
