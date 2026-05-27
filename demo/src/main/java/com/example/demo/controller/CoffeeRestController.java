package com.example.demo.controller;

import java.util.List;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.example.demo.model.Coffee;


@RestController
@RequestMapping("/api/v1/coffees")

public class CoffeeRestController {
    private final List<Coffee> coffees;

    
    public CoffeeRestController(List<Coffee> coffeeList){
        this.coffees = coffeeList;
    }

    @GetMapping
    public List<Coffee> getAllCoffees() {
        return coffees;
    }
}
