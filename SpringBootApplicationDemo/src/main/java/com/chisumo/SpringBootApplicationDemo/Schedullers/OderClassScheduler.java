package com.chisumo.SpringBootApplicationDemo.Schedullers;

import com.chisumo.SpringBootApplicationDemo.Entity.OrderClass;
import com.chisumo.SpringBootApplicationDemo.Repository.OrderClassRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OderClassScheduler{

    @Autowired
    OrderClassRepository orderClassRepository;

    @Scheduled(initialDelay = 10000, fixedDelay = 5000) //5s
    public void processPendingOrders(){
        System.out.println("Processing pending orders.");

        List<OrderClass> orders = orderClassRepository.findByStatus("PENDING");

        orders.forEach(order -> {
            order.setStatus("COMPLETED");
            System.out.println(order.getCustomerEmail());
            orderClassRepository.save(order);
        });
        System.out.println("Processes {} pending orders." + orders.size());
    }
}
