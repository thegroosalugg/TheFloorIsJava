package com.thegroosalugg.external;

import com.thegroosalugg.core.service.Service;
import org.springframework.stereotype.Component;

@Component // marks this class as a Spring-managed instance | bean (auto-created)
public class ExternalService implements Service  {

    // constructor not required: added just for system log
    public ExternalService() {
        // system.out.println === console.log; getClass: current class; getSimpleName: className without full package name
        System.out.println("__CONSTRUCTOR: " + getClass().getSimpleName()); // println: with new line
    }

    @Override
    public String execute() {
        return "external service";
    }
}
