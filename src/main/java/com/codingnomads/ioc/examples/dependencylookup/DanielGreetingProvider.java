package com.codingnomads.ioc.examples.dependencylookup;

public class DanielGreetingProvider implements GreetingProvider{

    @Override
    public String getGreeting() {
        return "Hola Daniel";
    }
}
