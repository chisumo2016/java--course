package com.chisumo.SpringBootApplicationDemo.Config;

import com.chisumo.SpringBootApplicationDemo.Service.CreditCardService;
import com.chisumo.SpringBootApplicationDemo.Service.CreditCardService;
import com.chisumo.SpringBootApplicationDemo.Service.GPayService;
import com.chisumo.SpringBootApplicationDemo.Service.PaymentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PaymentConfig {

    //@Bean
    public PaymentService creditCardPaymentService(){
        return new CreditCardService();
    }

    //@Bean
    public PaymentService gpayPaymentService()
    {
        return new GPayService();
    }

}
