package com.thegroosalugg.core.task;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component // marks this class as a Spring-managed instance | bean (auto-created)
// By default Beans are SINGLETON (same instance for each injection)
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE) // Prototype creates new bean instance per injection
public class ScopeTask implements Task {

    private final String instanceId;
    
    // constructor not required: added just for system log
    public ScopeTask() {
        // Calculate the unique memory address
        this.instanceId = Integer.toHexString(System.identityHashCode(this));
        System.out.println("__CONSTRUCTOR: ScopeTask [Instance Address: @" + this.instanceId + "]");
    }

    @Override // ensures this method matches the interface exactly
    public String execute() {
        return "Scope Task executed from instance: @" + this.instanceId;
    }
}
