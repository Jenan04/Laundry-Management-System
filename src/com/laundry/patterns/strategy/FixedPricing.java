// package patterns.strategy;
package com.laundry.patterns.strategy;
public class FixedPricing implements PricingStrategy {
    @Override
    public double calculate(double count) {
        return count * 5.0; 
    }
}