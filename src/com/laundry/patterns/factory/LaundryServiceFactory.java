package com.laundry.patterns.factory;
import com.laundry.model.LaundryOrder;

public class LaundryServiceFactory {
    public static LaundryOrder createOrder(String type, String id) {
        if (type.equalsIgnoreCase("VIP")) {
            return new LaundryOrder(id); 
        }
        return new LaundryOrder(id);
    }
}