package com.thegroosalugg.core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Component scanning takes place only in the root directory of Application.java
// scanBasePackages: allows adding of external directories for component scanning
@SpringBootApplication(scanBasePackages = {
        "com.thegroosalugg.core", // default component scanning directory
        "com.thegroosalugg.external" // external directory example
})
public class Application {
    static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
