package com.uca.pncspringcore012026.configuration;

import com.uca.pncspringcore012026.Coach;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SportConfiguration {

    @Bean
    public Coach tenisCoach() {
        return new Coach() {
            @Override
            public String getDailyWorkout() {
                return "Soy el entrenador de tenis";
            }
        };

    }
}
