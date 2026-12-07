package com.example.springannotationdemo.Service;

public class CreditCardService implements PaymentService{

    @Override
    public void processPayment(double amount) {
        System.out.println("Credit Card Payment processing");
    }
}
