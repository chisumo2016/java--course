package com.chisumo.SpringBootApplicationDemo.Service;

public class CreditCardService implements PaymentService {

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing payment using Credit Card");
    }
}
