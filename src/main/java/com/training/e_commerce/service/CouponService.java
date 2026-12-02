package com.training.e_commerce.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.training.e_commerce.beans.Coupon;
import com.training.e_commerce.dto.CouponDTO;
import com.training.e_commerce.exceptions.CouponNotValidException;
import com.training.e_commerce.repository.CouponRepository;
import com.training.e_commerce.repository.CustomerCouponRepository;
import com.training.e_commerce.repository.CustomerRepository;

@Service 
public class CouponService {

    private final CouponRepository couponRepository;
    private final CustomerCouponRepository customerCouponRepository;
    private final CustomerRepository customerRepository;

    public CouponService(CouponRepository couponRepository, CustomerRepository customerRepository,
        CustomerCouponRepository customerCouponRepository) {
        this.couponRepository = couponRepository;
        this.customerCouponRepository = customerCouponRepository;
        this.customerRepository = customerRepository;
    }

    public void isValid(Long couponId, Long customerId) {
        CouponDTO coupon = CouponDTO.fromEntity(couponRepository.findById(couponId).orElse(null));
//        CustomerDTO customer = CustomerDTO.fromEntity(customerRepository.findById(customerId).orElse(null));

        LocalDateTime date = LocalDateTime.now();

        if (coupon == null)
            throw new CouponNotValidException("Coupon does not exist.");

        // verify if the date is between expiration date and creation date
        if (!date.isBefore(coupon.getExpirationDate()) && !date.isAfter(coupon.getCreationDate()))
            throw new CouponNotValidException("Coupon was expired.");

        // verify if has available cupons
        if (coupon.getAvailableCoupons() == 0) {
            throw new CouponNotValidException("There are no available coupons");
        } 

        // verify if the user already used
        if (customerCouponRepository.existsByCustomerIdAndCouponId(customerId, couponId))
            throw new CouponNotValidException("User already used coupon.");
    }

    public void createCoupon(CouponDTO couponDTO) {
        Coupon coupon = couponDTO.toEntity(couponDTO);
        couponRepository.save(coupon);
    }

    public void useCoupon(Long couponId, Long customerId) {
        try {
            isValid(couponId, customerId);
            
        } catch (CouponNotValidException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
