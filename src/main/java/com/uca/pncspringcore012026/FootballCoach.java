package com.uca.pncspringcore012026;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class FootballCoach implements Coach {

    public FootballCoach(){
        System.out.println("Estoy en " + this.getClass().getSimpleName());
    }


    @Override
    public String getDailyWorkout() {
        return "Haz 5 goles";
    }
}
