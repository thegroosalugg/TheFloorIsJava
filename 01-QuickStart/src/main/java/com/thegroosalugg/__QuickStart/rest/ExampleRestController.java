package com.thegroosalugg.__QuickStart.rest; // Defines the namespace/package; must match folder structure

import org.springframework.web.bind.annotation.RestController; // Imports the annotation to mark a class as a REST controller
import org.springframework.web.bind.annotation.GetMapping;     // Imports the annotation to map HTTP GET requests to methods

@RestController // Marks this class as a Spring-managed REST controller
public class ExampleRestController { // Class name for this controller; can group multiple endpoints

    @GetMapping("/") // Maps HTTP GET requests for "/" path to this method
    public String shout() {
        return "My app";
    }
}
