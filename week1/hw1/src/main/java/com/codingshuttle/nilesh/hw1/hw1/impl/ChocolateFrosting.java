package com.codingshuttle.nilesh.hw1.hw1.impl;

import com.codingshuttle.nilesh.hw1.hw1.Frosting;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name="cake.frosting",havingValue = "chocolate")
public class ChocolateFrosting implements Frosting {
    @Override
    public String getFrostingType() {
        return "Chocolate Frosting Type";
    }
}
