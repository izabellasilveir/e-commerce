package com.training.e_commerce.exceptions;

public class CouponNotValidException extends RuntimeException {

    public CouponNotValidException(String message) {
        super(message);
    }
}
