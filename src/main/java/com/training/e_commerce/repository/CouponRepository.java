package com.training.e_commerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.training.e_commerce.beans.Coupon;

public interface CouponRepository extends JpaRepository<Coupon, Long> {

}
