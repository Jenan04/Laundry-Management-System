package com.laundry.model;

import com.laundry.patterns.state.*;
import com.laundry.patterns.strategy.PricingStrategy;
import com.laundry.patterns.observer.Observer; 
import java.util.ArrayList;
import java.util.List;

public class LaundryOrder {
    private String orderId;
    private OrderState state = new ReceivedState();
    private PricingStrategy pricingStrategy;
    private List<Observer> observers = new ArrayList<>(); 
    public LaundryOrder(String orderId) {
        this.orderId = orderId;
    }

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    private void notifyObservers() {
        for (Observer observer : observers) {
            observer.update("Updated");
        }
    }

    public void setState(OrderState state) {
        this.state = state;
        notifyObservers(); 
    }

    public void nextStep() {
        state.next(this);
    }
    
    public void previousStep() {
        state.prev(this);
    }

    public void printStatus() {
        state.printStatus();
    }
    
    public void setPricingStrategy(PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }

    public double calculateTotal(double amount) {
        return pricingStrategy.calculate(amount);
    }
}