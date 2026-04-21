package com.uca.pncspringcore012026;

import org.springframework.stereotype.Component;

@Component
public class CricketCoach implements Coach {

    public CricketCoach() {
        System.out.println("Estoy en " + this.getClass().getSimpleName());
    }

    @Override
    public String getDailyWorkout() {
        return "Descansa";
    }
}
