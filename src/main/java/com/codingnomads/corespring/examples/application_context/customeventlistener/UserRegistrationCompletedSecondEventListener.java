package com.codingnomads.corespring.examples.application_context.customeventlistener;

import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

@Component
public class UserRegistrationCompletedSecondEventListener implements ApplicationListener<UserRegistrationCompletedEvent> {

    @Override
    public void onApplicationEvent(UserRegistrationCompletedEvent event){
        System.out.println("-----Received UserRegistrationCompletedEvent--SECOND LISTENER !!!!---");
        System.out.println("-----I'm a second listener-----");
        System.out.println("----- Fired by: " + event.getSource());
    }
}
