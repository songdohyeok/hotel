package com.nhnacademy.exam.hotel.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/reservation-view")
    public String reservationView() {
        return "room-search";
    }

    @GetMapping("/my-reservations-view")
    public String myReservationsView() {
        return "my-reservations";
    }

    @GetMapping("/room-search-view")
    public String roomSearchView() {
        return "room-search";
    }
}