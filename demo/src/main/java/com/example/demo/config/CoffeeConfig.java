package com.example.demo.config;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.example.demo.model.Coffee;

@Configuration
public class CoffeeConfig {
    
    @Bean
    public Coffee espresso() {
        return new Coffee("ESP", "Espresso",3.50,true);
    }

    @Bean
    public Coffee latte() {
        return new Coffee("LAT", "Latte", 4.50, true);
    }

    @Bean
    public Coffee cappuccino() {
        return new Coffee("CAP", "Cappuccino", 4.25, false);
    }

    @Bean
    public List<Coffee> coffeList() {
        return new ArrayList<>(Arrays.asList(espresso(),latte(),cappuccino()));
    }
}
