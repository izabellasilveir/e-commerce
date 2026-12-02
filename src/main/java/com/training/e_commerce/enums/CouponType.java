package com.training.e_commerce.enums;

public enum CouponType {

    VALUE("value"),
    PERCENT("percent");

    private String type;

    private CouponType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
}
