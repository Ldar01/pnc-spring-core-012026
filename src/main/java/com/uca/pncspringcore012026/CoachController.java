package com.uca.pncspringcore012026;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("coach/")
public class CoachController {
    private Coach coach;
    private Coach anotherCoach;

    public CoachController(@Qualifier("tenisCoach") Coach coach,
                           @Qualifier("basketballCoach") Coach anotherCoach) {
        this.coach = coach;
        this.anotherCoach = anotherCoach;
    }

    @GetMapping("workout")
    public String getWorkout() {
        return coach.getDailyWorkout();
    }

    @GetMapping("check")
    public boolean check() {
        return coach.equals(anotherCoach);
    }
}
