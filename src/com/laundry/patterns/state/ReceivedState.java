package com.laundry.patterns.state;

import com.laundry.model.LaundryOrder;

public class ReceivedState implements OrderState {
    @Override
    public void next(LaundryOrder order) {
        order.setState(new WashingState());
    }

    @Override
    public void prev(LaundryOrder order) {
        System.out.println("The order is in its root state (Received).");
    }

    @Override
    public void printStatus() {
        System.out.println("Status: Order Received & Waiting for washing.");
    }
}