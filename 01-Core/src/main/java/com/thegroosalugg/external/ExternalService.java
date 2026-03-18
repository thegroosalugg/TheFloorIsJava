package com.thegroosalugg.external;

import com.thegroosalugg.core.service.Service;
import org.springframework.stereotype.Component;

@Component
public class ExternalService implements Service  {

    @Override
    public String execute() {
        return "external service";
    }
}
