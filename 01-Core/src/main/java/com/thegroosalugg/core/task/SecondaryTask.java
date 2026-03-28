package com.thegroosalugg.core.task;

import org.springframework.stereotype.Component;

@Component // marks this class as a Spring-managed instance | bean (auto-created)
public class SecondaryTask implements Task {
    @Override // ensures this method matches the interface exactly
    public String execute() {
        return "Secondary Task";
    }
}
