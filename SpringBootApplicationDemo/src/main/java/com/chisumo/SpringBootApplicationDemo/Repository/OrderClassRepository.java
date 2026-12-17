package com.chisumo.SpringBootApplicationDemo.Repository;

import com.chisumo.SpringBootApplicationDemo.Entity.OrderClass;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderClassRepository extends JpaRepository<OrderClass, Long> {
    List<OrderClass> findByStatus(String status);
}
