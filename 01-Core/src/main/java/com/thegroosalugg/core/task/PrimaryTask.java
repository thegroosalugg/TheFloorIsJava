package com.thegroosalugg.core.task;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component // marks this class as a Spring-managed instance | bean (auto-created)
@Primary // ** PRIMARY marks this implementation as the default. Is overridden by QUALIFIER if used
public class PrimaryTask implements Task {

    // constructor not required: added just for system log
    public PrimaryTask() {
        // system.out.println === console.log; getClass: current class; getSimpleName: className without full package name
        System.out.println("__CONSTRUCTOR: " + getClass().getSimpleName()); // println: with new line
    }
    
    @Override // ensures this method matches the interface exactly
    public String execute() {
        return "Primary Task";
    }
}
