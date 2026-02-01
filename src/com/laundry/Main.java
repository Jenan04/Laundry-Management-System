package com.laundry;

import com.laundry.model.LaundryOrder;
import com.laundry.patterns.strategy.*;
import com.laundry.patterns.state.*;
import com.laundry.patterns.observer.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Laundry Management System Simulation ===\n");

        LaundryOrder myOrder = new LaundryOrder("ORD-001");
        System.out.println(">> Testing Strategy Pattern:");
        
        myOrder.setPricingStrategy(new WeightPricing());
        System.out.println("Total for 5kg (Standard): $" + myOrder.calculateTotal(5));

        myOrder.setPricingStrategy(new FixedPricing());
        System.out.println("Total for 2 pieces (Dry Clean): $" + myOrder.calculateTotal(2));
        
        System.out.println("\n------------------------------------------\n");

        System.out.println(">> Testing State Pattern:");
        
        myOrder.printStatus(); 
        
        myOrder.nextStep();    
        myOrder.printStatus(); 
        
        myOrder.nextStep();    
        
        myOrder.addObserver(new SMSNotification()); 

       System.out.println(">> Changing state to trigger notification:");
       myOrder.nextStep();
        System.out.println("\nSimulation Finished Successfully.");
    }
}