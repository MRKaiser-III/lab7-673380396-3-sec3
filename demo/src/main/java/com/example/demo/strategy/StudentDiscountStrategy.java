package com.example.demo.strategy;

import org.springframework.stereotype.Component;

@Component
public class StudentDiscountStrategy implements DiscountStrategy {
    @Override
    public double applyDiscount(double price) {
        return price * 0.90; // ลด 10%
    }

    @Override
    public String getDescription() {
        return "ส่วนลดนักศึกษา (10%)";
    }
}
