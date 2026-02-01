package com.laundry.patterns.strategy;

public class WeightPricing implements PricingStrategy {
    @Override
    public double calculate(double weight) {
        return weight * 1.5; 
    }
}