package com.bookmymovie.movie.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookingController {
    
    @GetMapping("/movie")
    public String getMovie()
    {
        return "This is for movie selected";
    }
    
    @GetMapping("/theatres")
    public String getTheatres()
    {
        return "This is for theatre selected";
    }
    
    @GetMapping("/location")
    public String getLocations()
    {
        return "This is for location selected";
    }
}
