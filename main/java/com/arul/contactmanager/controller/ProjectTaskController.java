
package com.arul.contactmanager.controller;

import com.arul.contactmanager.service.ProjectTaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class ProjectTaskController {

    private final ProjectTaskService taskService;

    public ProjectTaskController(ProjectTaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/dependency")
    public String addDependency(
            @RequestParam String task,
            @RequestParam String dependentTask) {

        taskService.addDependency(task, dependentTask);

        return "Dependency added successfully.";
    }

    @GetMapping("/order")
    public List<String> getTaskOrder() {
        return taskService.getTaskOrder();
    }
}
