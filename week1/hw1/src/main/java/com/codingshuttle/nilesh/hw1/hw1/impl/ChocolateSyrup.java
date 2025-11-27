package com.codingshuttle.nilesh.hw1.hw1.impl;

import com.codingshuttle.nilesh.hw1.hw1.Syrup;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name="cake.syrup",havingValue = "chocolate")
public class ChocolateSyrup implements Syrup {
    @Override
    public String getSyrupType() {
        return "Chocolate syrup type";
    }
}
