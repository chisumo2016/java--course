package com.example.springannotationdemo;

import com.example.springannotationdemo.Service.PaymentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SpringannotationdemoApplication {

	public static void main(String[] args) {

		ConfigurableApplicationContext applicationContext = SpringApplication.run(SpringannotationdemoApplication.class, args);

		applicationContext.getBean("productService");
		//applicationContext.getBean("creditCardPaymentService");
		applicationContext.getBean("gpayPaymentService");
		System.out.println("content created");
	}

}
