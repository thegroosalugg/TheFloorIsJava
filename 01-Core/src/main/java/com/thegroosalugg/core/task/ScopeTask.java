package com.thegroosalugg.core.task;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component // marks this class as a Spring-managed instance | bean (auto-created)
// By default Beans are SINGLETON (same instance for each injection)
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE) // Prototype creates new bean instance per injection
public class ScopeTask implements Task {

    // constructor not required: added just for system log
    public ScopeTask() {
        System.out.println("__CONSTRUCTOR: " + getClass().getSimpleName());
    }

    @Override // ensures this method matches the interface exactly
    public String execute() {
        return "Scope Task";
    }
}
