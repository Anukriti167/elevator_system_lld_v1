package com.anukriti.elevator_system_lld.strategy;

import com.anukriti.elevator_system_lld.model.Elevator;
import com.anukriti.elevator_system_lld.model.command_pattern.ElevatorRequest;
import com.anukriti.elevator_system_lld.model.common_enums.Direction;

import java.util.Queue;

public class FCFSSchedulingStrategy implements SchedulingStrategy{
    @Override
    public int getNextStop(Elevator elevator) {
        Direction elevatorDirection = elevator.getDirection();
        int currentFloor = elevator.getCurrentFloor();
        Queue<ElevatorRequest> requestQueue = elevator.getRequests();

        if (requestQueue.isEmpty()) return currentFloor;

        int nextRequestedFloor = requestQueue.poll().getFloor();

        if (nextRequestedFloor == currentFloor){
            return currentFloor;
        }

        if (elevatorDirection == Direction.IDLE){
            elevator.setDirection(
                    nextRequestedFloor > currentFloor
                    ? Direction.UP
                    : Direction.DOWN
            );
        } else if(elevatorDirection == Direction.UP
                && nextRequestedFloor < currentFloor){
            elevator.setDirection(Direction.DOWN);
        } else if (nextRequestedFloor > currentFloor){
            elevator.setDirection(Direction.UP);
        }
        return nextRequestedFloor;
    }
}
