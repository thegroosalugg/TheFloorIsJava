package com.thegroosalugg.core.controllers; // Defines the namespace/package; must match folder structure

import com.thegroosalugg.core.service.Service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RestController; // Imports the annotation to mark a class as a REST controller
import org.springframework.web.bind.annotation.GetMapping;     // Imports the annotation to map HTTP GET requests to methods

@RestController // Marks this class as a Spring-managed REST controller
public class ApiController { // Class name for this controller; can group multiple endpoints

    @Value("${app.place}")
    private String place;

    @Value("${app.time}")
    private String time;

    @GetMapping("/") // Maps HTTP GET requests for "/" path to this method
    public String home() {
        return place + ", " + time; // does not support interpolation; must use concatenation
    }

    // field to store injected dependency | TS: let service: Service; Final: value is never re-assigned
    private final Service service;

    // constructor where dependency is injected by Spring | TS: constructor(service: Service) { this.service = service }
    public ApiController(Service service) {
        this.service = service; // assign injected instance to field | TS: this.service = service
    }

    // maps GET request to /run | TS: app.get('/run', (req, res) => ...)
    @GetMapping("/run")
    public String run() {
        return service.execute(); // call method on injected service and return result | TS: return service.execute()
    }
}
