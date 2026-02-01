package com.laundry.patterns.observer;

public class SMSNotification implements Observer {
    @Override
    public void update(String status) {
        System.out.println("[SMS] Notification: Your order is now " + status);
    }
}