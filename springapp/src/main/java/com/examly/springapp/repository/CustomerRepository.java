// package com.examly.springapp.repository;

// public class CustomerRepository {
    
// }
// package com.examly.springapp.repository;

// import com.examly.springapp.model.Customer;
// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.stereotype.Repository;

// @Repository
// public interface CustomerRepository extends JpaRepository<Customer, Long> {
// }
package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.examly.springapp.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
