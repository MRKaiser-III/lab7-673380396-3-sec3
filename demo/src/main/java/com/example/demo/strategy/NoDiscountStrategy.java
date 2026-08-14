package com.example.demo.strategy;

import org.springframework.stereotype.Component;

@Component
public class NoDiscountStrategy implements DiscountStrategy {
    @Override
    public double applyDiscount(double price) {
        return price;
    }

    @Override
    public String getDescription() {
        return "ราคาปกติ (ไม่มีส่วนลด)";
    }
}
