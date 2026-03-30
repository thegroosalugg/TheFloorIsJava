package com.thegroosalugg.core.task;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component // marks this class as a Spring-managed instance | bean (auto-created)
@Lazy // loads the bean only when needed - not during spring initialisation. Must be set at BEAN & at INJECTION POINT
public class LazyTask implements Task {

    // constructor not required: added just for system log
    public LazyTask() {
        // this log will not appear in console during creation due to @Lazy
        System.out.println("__CONSTRUCTOR: " + getClass().getSimpleName());
    }
    
    @Override // ensures this method matches the interface exactly
    public String execute() {
        return "Lazy Task";
    }
}
