package com.akshay.Week1.work.imp;

import com.akshay.Week1.work.Frosting;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "cake.type" ,havingValue ="chocolate" )
public class ChocolateFrosting implements Frosting {

    @Override
    public String getFrostingType() {
        return "Getting  Chocolate Frosting";
    }
}
