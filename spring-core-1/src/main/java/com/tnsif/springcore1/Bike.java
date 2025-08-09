package com.tnsif.springcore1;

import org.springframework.stereotype.Component;

@Component("vehicleBean") // "vehicleBean" is the bean ID
public class Bike {
    public void drive() {
        System.out.println("Bike is running.");
    }
}
