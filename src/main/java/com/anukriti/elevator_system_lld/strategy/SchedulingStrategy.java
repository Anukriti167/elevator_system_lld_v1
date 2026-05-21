package com.anukriti.elevator_system_lld.strategy;

import com.anukriti.elevator_system_lld.model.Elevator;

public interface SchedulingStrategy {
    //Determine the next stop in the elevator
    int getNextStop(Elevator elevator);
}
