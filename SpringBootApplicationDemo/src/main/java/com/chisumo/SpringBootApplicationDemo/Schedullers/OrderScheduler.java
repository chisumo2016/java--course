package com.chisumo.SpringBootApplicationDemo.Schedullers;

import com.chisumo.SpringBootApplicationDemo.Entity.Order;
import com.chisumo.SpringBootApplicationDemo.Entity.OrderClass;
import com.chisumo.SpringBootApplicationDemo.Repository.OrderClassRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderScheduler {

    @Autowired
    OrderClassRepository orderClassRepository;

    @Scheduled(fixedRate = 1000)
    public void processPendingOrders() {
        System.out.println("Processing Orders");
        List<OrderClass> orders = orderClassRepository.findByStatus("PENDING");
        orders.forEach(order -> {
            order.setStatus("COMPLETED");
            System.out.println(order.getCustomerEmail());
            orderClassRepository.save(order);
        });
        System.out.println("Processed pending orders"+ orders.size());
    }
}
