package com.chisumo.SpringBootApplicationDemo.Service;

import org.springframework.stereotype.Service;

@Service
public class CreditCardService implements PaymentService {

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing payment using Credit Card");
    }
}
