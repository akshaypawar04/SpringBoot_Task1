package com.tka.myfirstSB_project.controller;

import java.util.ArrayList;
import java.util.stream.Stream;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class MyController {

    @GetMapping("/teams")
    public String FirstApi() {
        return "This is my first Spring Boot API......";
    }

    @GetMapping("/get-data")
    public int[] SecondApi() {
        int data[] = {1, 2, 3, 4, 5};
        return data;
    }

    @GetMapping("/teams-list")
    public ArrayList<String> getTeams1() {

        ArrayList<String> teams = new ArrayList<>();

        teams.add("MI");
        teams.add("CSK");
        teams.add("RCB");
        teams.add("KKR");
        teams.add("SRH");

        return teams;
    }

    }
