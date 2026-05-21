package com.thegroosalugg.core.controllers;

import com.thegroosalugg.core.task.Task;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TaskController {
    // =====================
    // ** 1 @PRIMARY INJECTION DEMO **
    // =====================
    private final Task task;

    // when multiple task implementations exist, if one is marked as @Primary, it will be auto-injected
    public TaskController(Task task) {
        this.task = task;
    }
    
    @GetMapping("/task")
    public String run() {
        return task.execute();
    }
    
    // =====================
    // ** 2 @LAZY LOADING DEMO
    // =====================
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

    // =====================
    // ** 3 @SCOPE BEAN DEMO
    // =====================
    @Autowired
    @Qualifier("scopeTask")
    private Task scopeInstanceA; // uses SCOPE_PROTOTYPE to create new bean instances per injection

    @Autowired
    @Qualifier("scopeTask")
    private Task scopeInstanceB;

    @GetMapping("/task/scope")
    public String checkScope() {
        // Identity comparison (checks if they point to the exact same memory address)
        boolean isSameInstance = (scopeInstanceA == scopeInstanceB);

        return "Is Instance A the same as Instance B? " + isSameInstance;
    }

    // =====================
    // ** 4 Config Bean
    // =====================
    @Autowired
    @Qualifier("customId") // Looks for a bean explicitly named "customId" instead of the class name
    private Task configTask;

    @GetMapping("/task/config")
    public String config() {
        return configTask.execute();
    }

    // =====================
    // ** 5 LifeCycle Methods
    // =====================
    
    // when class is initialised
    @PostConstruct
    public void init() { // must return void
        System.out.println(">>> LIFECYCLE: @PostConstruct - TaskController is ready!");
    }

    // when app shuts down
    @PreDestroy
    public void destroy() {
        System.out.println(">>> LIFECYCLE: @PreDestroy - TaskController is shutting down!");
    }
}

// In contrast to the other scopes, Spring does not manage the complete lifecycle of a prototype bean: 
// the container instantiates, configures, and otherwise assembles a prototype object, 
// and hands it to the client, with no further record of that prototype instance.
// Thus, although initialization lifecycle callback methods are called on all objects regardless of scope, 
// in the case of prototypes, configured destruction lifecycle callbacks are not called. 
// The client code must clean up prototype-scoped objects and release expensive resources that the prototype bean(s) are holding.
