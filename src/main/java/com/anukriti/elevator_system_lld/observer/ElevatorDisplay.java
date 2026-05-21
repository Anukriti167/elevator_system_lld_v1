package com.anukriti.elevator_system_lld.observer;

import com.anukriti.elevator_system_lld.model.Elevator;
import com.anukriti.elevator_system_lld.model.common_enums.ElevatorState;

public class ElevatorDisplay implements ElevatorObserver{
    @Override
    public void onElevatorStateChange(Elevator elevator, ElevatorState state) {
        System.out.println("Elevator" + elevator.getId() + "State changed to " + state);
    }

    @Override
    public void onElevatorFloorChange(Elevator elevator, int floor) {
        System.out.println("Elevator" + elevator.getId() + "moved to floor " + floor);
    }
}
