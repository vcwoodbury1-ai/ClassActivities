package com.luv2code.springboot.demo.mycoolapp.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Value;

@RestController
public class FunRestController {

    @Value("${fav.sport}")
    private String sport;

    @Value("${fav.food}")
    private String food;

    @Value("${fav.subject}")
    private String subject;

    @Value("${fav.vehicle}")
    private String vehicle;

    // expose "/" that return "Hello World"

    @GetMapping("/")
    public String sayHello() {
        return "Hello World!";
    }

    // expose a new endpoint for "workout"

    @GetMapping("/workout")
    public String getDailyWorkout() {
        return "Run a hard 5k!";
    }

    // expose a new endpoint for "fortune"

    @GetMapping("/fortune")
    public String getDailyFortune() {
        return "Today is your lucky day.";
    }

    // my 4

    @GetMapping("/sports")
    public String getSport() {
        return "My favorite sport is " + sport;
    }

    @GetMapping("/food")
    public String getFood() {
        return "My favorite food is " + food;
    }

    @GetMapping("/subject")
    public String getSubject() {
        return "My favorite subject is " + subject;
    }

    @GetMapping("/vehicle")
    public String getVehicle() {
        return "My favorite vehicle is " + vehicle;
    }
}









