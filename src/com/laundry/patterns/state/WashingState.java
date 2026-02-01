package com.laundry.patterns.state;

import com.laundry.model.LaundryOrder;

public class WashingState implements OrderState {
    @Override
    public void next(LaundryOrder order) {
        System.out.println("Moving to next stage...");
    }

    @Override
    public void prev(LaundryOrder order) {
        order.setState(new ReceivedState());
    }

    @Override
    public void printStatus() {
        System.out.println("Status: Order is being washed right now.");
    }
}