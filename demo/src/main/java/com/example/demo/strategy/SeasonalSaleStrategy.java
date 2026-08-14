package com.example.demo.strategy;

import org.springframework.stereotype.Component;

@Component
public class SeasonalSaleStrategy implements DiscountStrategy {
    @Override
    public double applyDiscount(double price) {
        return price * 0.80; // ลด 20%
    }

    @Override
    public String getDescription() {
        return "ส่วนลดเทศกาล (20%)";
    }
}