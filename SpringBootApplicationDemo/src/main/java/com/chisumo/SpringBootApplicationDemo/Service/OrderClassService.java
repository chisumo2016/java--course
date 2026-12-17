package com.chisumo.SpringBootApplicationDemo.Service;

import com.chisumo.SpringBootApplicationDemo.Dto.OrderRequest;
import com.chisumo.SpringBootApplicationDemo.Entity.OrderClass;
import com.chisumo.SpringBootApplicationDemo.Repository.OrderClassRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderClassService {
    @Autowired
    private OrderClassRepository orderClassRepository;

    public OrderClass createOrder(OrderRequest request) {
        System.out.println("tsdddd");
        OrderClass orderClass = new OrderClass();
        orderClass.setCustomerEmail(request.getCustomerEmail());
        return orderClassRepository.save(orderClass);
    }
    public List<OrderClass> getAllOrders() {
        return orderClassRepository.findAll();
    }
}
