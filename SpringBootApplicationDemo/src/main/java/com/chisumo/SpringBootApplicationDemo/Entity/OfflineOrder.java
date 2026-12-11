package com.chisumo.SpringBootApplicationDemo.Entity;

import org.springframework.stereotype.Component;

@Component
public class OfflineOrder implements Order{

    public OfflineOrder() {
        System.out.println("Online Order");
    }
}
