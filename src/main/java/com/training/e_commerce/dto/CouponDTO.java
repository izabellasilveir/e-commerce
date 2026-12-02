package com.training.e_commerce.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.training.e_commerce.beans.Coupon;
import com.training.e_commerce.enums.CouponType;

public class CouponDTO {

    private Long id;
    private BigDecimal value;
    private LocalDateTime expirationDate;
    private LocalDateTime creationDate;
    private boolean isActive;
    private Integer availableCoupons;
    private String couponType;

    public CouponDTO() {}

    public CouponDTO(Long id, BigDecimal value, LocalDateTime expirationDate, LocalDateTime creationDate,
            boolean isActive, Integer availableCoupons, String couponType) {
        this.id = id;
        this.value = value;
        this.expirationDate = expirationDate;
        this.creationDate = creationDate;
        this.isActive = isActive;
        this.availableCoupons = availableCoupons;
        this.couponType = couponType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getValue() {
        return value;
    }

    public void setValue(BigDecimal value) {
        this.value = value;
    }

    public LocalDateTime getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDateTime expirationDate) {
        this.expirationDate = expirationDate;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }

    public Integer getAvailableCoupons() {
        return availableCoupons;
    }

    public void setAvailableCoupons(Integer availableCoupons) {
        this.availableCoupons = availableCoupons;
    }    

    public String getCouponType() {
        return couponType;
    }

    public void setCouponType(String couponType) {
        this.couponType = couponType;
    }

    public static CouponDTO fromEntity(Coupon coupon) {
        CouponDTO dto = new CouponDTO();
        dto.setId(coupon.getId());
        dto.setActive(coupon.isActive());
        dto.setCreationDate(coupon.getCreationDate());
        dto.setExpirationDate(coupon.getExpirationDate());
        dto.setValue(coupon.getValue());
        dto.setCouponType(coupon.getCouponType().getType());

        return dto;
    }

    public Coupon toEntity(CouponDTO coupon) {
        Coupon entity = new Coupon();
        entity.setId(coupon.getId());
        entity.setActive(coupon.isActive());
        entity.setCreationDate(coupon.getCreationDate());
        entity.setExpirationDate(coupon.getExpirationDate());
        entity.setValue(coupon.getValue());
        entity.setCouponType(CouponType.valueOf(coupon.getCouponType()));
        
        return entity;
    }
}
