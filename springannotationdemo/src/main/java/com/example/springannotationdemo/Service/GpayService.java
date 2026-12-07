package com.example.springannotationdemo.Service;

public class GpayService implements PaymentService{

    @Override
    public void processPayment(double amount) {
        System.out.println("GPay Payment processing");
    }
}
