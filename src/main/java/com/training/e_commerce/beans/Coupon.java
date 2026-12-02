package com.training.e_commerce.beans;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.training.e_commerce.enums.CouponType;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Coupon {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private BigDecimal value;
    private LocalDateTime expirationDate;
    private LocalDateTime creationDate;
    private boolean isActive;
    private Integer availableCoupons;
    private CouponType couponType;
}
