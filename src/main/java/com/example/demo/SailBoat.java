package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SailBoat {

    Person skipper;

    @Autowired
    public SailBoat(Person skipper) {
        this.skipper = skipper;
    }



}
