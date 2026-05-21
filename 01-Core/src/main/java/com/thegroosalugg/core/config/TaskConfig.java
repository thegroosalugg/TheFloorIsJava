package com.thegroosalugg.core.config;

import com.thegroosalugg.core.task.ConfigTask;
import com.thegroosalugg.core.task.Task;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration // Tells Spring this class contains manual bean definitions/recipes
public class TaskConfig {

    // @Bean tells Spring: "Execute this method, take the returned object, 
    // and keep it in the application context container as a managed Bean."
    // Passing a string like "customId" overrides the default method name alias.
    @Bean("customId")
    public Task configTask() {
        // We manually instantiate the object. 
        // This is crucial when dealing with third-party libraries where you cannot use @Component.
        return new ConfigTask();
    }
}