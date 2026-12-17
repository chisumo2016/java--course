package com.chisumo.SpringBootApplicationDemo;

import com.chisumo.SpringBootApplicationDemo.Service.DeprecatedUtilityService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication

//@ComponentScan(
//		basePackages = "com.chisumo.SpringBootApplicationDemo",
//		excludeFilters = @ComponentScan.Filter(
//				type = FilterType.ASSIGNABLE_TYPE,
//				classes = {DeprecatedUtilityService.class}
//		)
//)
@EnableTransactionManagement
@EnableScheduling
//@EnableCaching
public class SpringBootApplicationDemoApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext applicationContext = SpringApplication.run(SpringBootApplicationDemoApplication.class, args);

		System.out.println("content created");

		//applicationContext.close(); //Bean will be destroyed when the application context is closed.
	}

}
