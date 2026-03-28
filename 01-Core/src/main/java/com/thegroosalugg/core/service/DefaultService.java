package com.thegroosalugg.core.service;

import org.springframework.stereotype.Component;

@Component // marks this class as a Spring-managed instance | bean (auto-created)
public class DefaultService implements Service {

    @Override // ensures this method matches the interface exactly
    public String execute() {
        return "default service";
    }
}
