package com.training.e_commerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.training.e_commerce.beans.CustomerCoupon;

@Repository 
public interface CustomerCouponRepository extends JpaRepository<CustomerCoupon, Long> {

    boolean existsByCustomerIdAndCouponId(Long customerId, Long couponId);
}
