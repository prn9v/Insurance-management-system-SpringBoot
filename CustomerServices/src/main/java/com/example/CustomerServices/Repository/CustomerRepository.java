package com.example.CustomerServices.Repository;

import com.example.CustomerServices.Entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
