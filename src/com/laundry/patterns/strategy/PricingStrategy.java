package com.laundry.patterns.strategy;

public interface PricingStrategy {
    double calculate(double amount);
}