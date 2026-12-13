package com.chisumo.SpringBootApplicationDemo.Service;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class CheckoutService {

//    @Autowired
//    @Qualifier("GPayService")
      private  final PaymentService paymentService;

      @Autowired
    public CheckoutService( PaymentService paymentService) { //@Qualifier("GPayService")
        this.paymentService = paymentService;
    }

    @PostConstruct
    public void init() {
       System.out.println("CheckoutService initialized");
    }

    public void checkoutOrder(double amount) {
        paymentService.processPayment(amount);
        System.out.println("Checkout order for amount " + amount);

    }
}
