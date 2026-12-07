package com.example.springannotationdemo.Config;

import com.example.springannotationdemo.Service.CreditCardService;
import com.example.springannotationdemo.Service.GpayService;
import com.example.springannotationdemo.Service.PaymentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PaymentConfig {

    @Bean
    public PaymentService creditCardPayment() {
        return new CreditCardService();
    }

    @Bean
    public PaymentService gpayPaymentService() {
        return  new GpayService();
    }
}
