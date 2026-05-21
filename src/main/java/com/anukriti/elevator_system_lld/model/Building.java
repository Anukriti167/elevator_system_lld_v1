package com.anukriti.elevator_system_lld.model;

import com.anukriti.elevator_system_lld.controller.ElevatorController;
import lombok.Getter;

@Getter
public class Building {
    private String name;
    private int numberOfFloors;
    private ElevatorController elevatorController;

    public Building(String name, int numberOfFloors, int numberOfElevator){
        this.name = name;
        this.numberOfFloors = numberOfFloors;
        this.elevatorController = new ElevatorController(numberOfElevator, numberOfFloors);
    }
}
