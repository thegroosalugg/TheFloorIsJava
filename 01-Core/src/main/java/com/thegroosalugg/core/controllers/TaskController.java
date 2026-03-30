package com.thegroosalugg.core.controllers;

import com.thegroosalugg.core.task.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TaskController {
    // ** INJECTION CONTINUED **
    private final Task task;

    // when multiple task implementations exist, if one is marked as @Primary, it will be auto-injected
    public TaskController(Task task) {
        this.task = task;
    }
    
    @GetMapping("/task")
    public String run() {
        return task.execute();
    }
    
    // ** @LAZY Loading demo
    private Task lazyTask;
    
    @Autowired
    @Lazy // Lazy set at INJECTION POINT
    public void setSecondaryTask(@Qualifier("lazyTask") Task lazyTask) {
        this.lazyTask = lazyTask;
    }
    
    @GetMapping("/task/lazy") 
    public String lazy() {
        return lazyTask.execute();
    }
}
