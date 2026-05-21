package com.thegroosalugg.core.controllers; // Defines the namespace/package; must match folder structure

import com.thegroosalugg.core.service.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RestController; // Imports the annotation to mark a class as a REST controller
import org.springframework.web.bind.annotation.GetMapping;     // Imports the annotation to map HTTP GET requests to methods

@RestController // Marks this class as a Spring-managed REST controller
public class ServiceController { // Class name for this controller; can group multiple endpoints

    // =====================
    // ** 1 VALUE INJECTION ** (resources/application.properties)
    // =====================
    @Value("${app.place}")
    private String place;

    @Value("${app.time}")
    private String time;

    @GetMapping("/") // Maps HTTP GET requests for "/" path to this method
    public String home() {
        return place + ", " + time; // does not support interpolation; must use concatenation
    }

    // =====================
    // ** 2 CONSTRUCTOR INJECTION ** (executes during creation of this class)
    // =====================
    private final Service constructorDefault; // values that are never reassigned are FINAL
    private final Service constructorExternal;

    // Autowired not required with single constructor;
    // Injections are grouped together: Spring cannot inject from multiple constructors
    public ServiceController( // ** CONSTRUCTOR function name matches this class name exactly
                              // Tells spring which implementation to inject. Identifier must match class name
                              @Qualifier("defaultService") Service defaultService,
                              @Qualifier("externalService") Service externalService // must use COMPONENT SCANNING in Application.java to be discoverable
    ) {
        // assign injected instance to field (use THIS keyword if (class prop name === parameter name))
        this.constructorDefault = defaultService;
        this.constructorExternal = externalService;
    }

    // =====================
    // ** 3 SETTER INJECTION ** (executes after this class is already created)
    // =====================
    private Service setterDefault; // values are not resolved yet - cannot be final
    private Service setterExternal;

    // Setter injections can be provided or changed later: each is set independently & not grouped like in constructor
    @Autowired // always required for setter injection
    public void setDefaultService( // ** SETTER functions can be any name
            @Qualifier("defaultService") Service defaultService
    ) {
        this.setterDefault = defaultService;
    }

    @Autowired
    public void setExternalService(
            @Qualifier("externalService") Service externalService
    ) {
        this.setterExternal = externalService;
    }

    // ** Return injected data at endpoints **
    @GetMapping("/service") // maps GET request to /run | TS: app.get('/run', (req, res) => ...)
    public String run() {
        String lineBreak = "<br>";
        String constructorLog = " with constructor" + lineBreak;
        String setterLog = " with setter" + lineBreak;
        String result1 = constructorDefault.execute() + constructorLog;
        String result2 = constructorExternal.execute() + constructorLog;
        String result3 = setterDefault.execute() + setterLog;
        String result4 = setterExternal.execute() + setterLog;
        return result1 + result2 + result3 + result4;
    }
}
