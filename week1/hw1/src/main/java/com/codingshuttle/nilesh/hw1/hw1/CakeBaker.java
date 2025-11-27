package com.codingshuttle.nilesh.hw1.hw1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CakeBaker {


private final Frosting frosting;


private final Syrup syrup;

public CakeBaker(Syrup syrup, Frosting frosting){

    this.syrup = syrup;
    this.frosting = frosting;
}
    public void bakeCake(){
        System.out.println("Bake Cake Method");
        System.out.println(frosting.getFrostingType());
        System.out.println(syrup.getSyrupType());
    }
}
