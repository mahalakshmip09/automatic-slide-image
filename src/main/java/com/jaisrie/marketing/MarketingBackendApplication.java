package com.jaisrie.marketing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MarketingBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(MarketingBackendApplication.class, args);
        System.out.println("=================================================");
        System.out.println(" Jaisrie Marketing backend started successfully ");
        System.out.println(" API ready at: http://localhost:8080/api/customers ");
        System.out.println("=================================================");
    }
}
