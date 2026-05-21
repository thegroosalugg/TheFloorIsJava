package com.thegroosalugg.core.task;

public class ConfigTask implements Task {

    public ConfigTask() {
        System.out.println("__CONSTRUCTOR: " + getClass().getSimpleName());
    }

    @Override
    public String execute() {
        return "Config Task";
    }
}
