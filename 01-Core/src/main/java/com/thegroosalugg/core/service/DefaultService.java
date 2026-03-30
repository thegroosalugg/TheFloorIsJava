package com.thegroosalugg.core.service;

import org.springframework.stereotype.Component;

@Component // marks this class as a Spring-managed instance | bean (auto-created)
public class DefaultService implements Service {

    // constructor not required: added just for system log
    public DefaultService() {
        // system.out.println === console.log; getClass: current class; getSimpleName: className without full package name
        System.out.println("__CONSTRUCTOR: " + getClass().getSimpleName()); // println: with new line
    }

    @Override // ensures this method matches the interface exactly
    public String execute() {
        return "default service";
    }
}
