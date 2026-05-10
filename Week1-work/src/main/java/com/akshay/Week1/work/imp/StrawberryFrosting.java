package com.akshay.Week1.work.imp;

import com.akshay.Week1.work.Frosting;
import com.akshay.Week1.work.Syrup;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name ="cake.type",havingValue = "strawberry")
public class StrawberryFrosting implements Frosting {


    @Override
    public String getFrostingType() {
        return "Getting Strawberry Frosting";
    }
}
