package com.laundry.patterns.state;

import com.laundry.model.LaundryOrder;

public interface OrderState {
    void next(LaundryOrder order);
    void prev(LaundryOrder order);
    void printStatus();
}