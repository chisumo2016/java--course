package com.chisumo.SpringBootApplicationDemo.Controller;

import com.chisumo.SpringBootApplicationDemo.Dto.CronUpdateRequest;
import com.chisumo.SpringBootApplicationDemo.Entity.ScheduleConfig;
import com.chisumo.SpringBootApplicationDemo.Repository.ScheduleConfigRepository;
import com.chisumo.SpringBootApplicationDemo.Schedullers.DynamicSchedulerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/scheduler")
public class SchedulerController {

    @Autowired
    private ScheduleConfigRepository scheduleConfigRepository;

    @Autowired
    private DynamicSchedulerService dynamicSchedulerService;


    @PostMapping("/update-cron")
    public ResponseEntity<String> updateCron(@RequestBody CronUpdateRequest request) {
        dynamicSchedulerService.updateCronExpression(request.getTaskName(), request.getCronExpression());
        return ResponseEntity.ok("Cron expression updated successfully!");
    }

    @GetMapping("/get-schedule-config")
    public ResponseEntity<List<ScheduleConfig>> getScheduleConfig() {
        List<ScheduleConfig> scheduleConfigs = scheduleConfigRepository.findAll();
        return ResponseEntity.ok(scheduleConfigs);
    }
}
