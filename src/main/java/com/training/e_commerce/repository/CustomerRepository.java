package com.training.e_commerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.training.e_commerce.beans.Coupon;
import com.training.e_commerce.beans.Customer;

@Repository 
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    List<Coupon> findCouponByCustomerId();
    
}
