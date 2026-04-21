package com.uca.pncspringcore012026;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
//@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class BasketballCoach implements Coach{

    public BasketballCoach(){
        System.out.println("Estoy en " + this.getClass().getSimpleName());
    }

    @Override
    public String getDailyWorkout() {
        return "Haz 10 canastas";
    }

    @PostConstruct
    public void init(){
        System.out.println("Iniciando coach " + this.getClass().getSimpleName());
    }

    @PreDestroy
    public void destroy(){
        System.out.println("Finalizando coach " + this.getClass().getSimpleName());
    }
}
