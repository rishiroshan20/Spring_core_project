package com.tnsif.springcore1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Bike bike = (Bike) context.getBean("vehicleBean");
        bike.drive();
    }
}
