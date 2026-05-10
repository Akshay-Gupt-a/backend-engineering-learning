package com.akshay.Week1.work;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CakeBaker {
   @Autowired
   Frosting frosting;
   @Autowired
   Syrup syrup;
    public void bakeCake(){
        System.out.println(frosting.getFrostingType());
        System.out.println(syrup.getSyrupType());
        System.out.println("Not it is your cake...");
    }
}
