package com.anukriti.elevator_system_lld.strategy;

import com.anukriti.elevator_system_lld.model.Elevator;
import com.anukriti.elevator_system_lld.model.command_pattern.ElevatorRequest;
import com.anukriti.elevator_system_lld.model.common_enums.Direction;

import java.util.Queue;

public class LookSchedulingStrategy implements SchedulingStrategy {
    @Override
    public int getNextStop(Elevator elevator) {
        int currentFloor = elevator.getCurrentFloor();
        Queue<ElevatorRequest> requests = elevator.getRequests();

        if(requests == null || requests.isEmpty()) return currentFloor;

        ElevatorRequest primaryRequest = requests.peek();
        int primaryFloor = primaryRequest.getFloor();

        Direction travelDirection;
        if (primaryFloor > currentFloor){
            travelDirection = Direction.UP;
        } else if (primaryFloor < currentFloor){
            travelDirection = Direction.DOWN;
        } else {
            return currentFloor;
        }

        Integer candidate = null;
        for (ElevatorRequest req: requests){
            int reqFloor = req.getFloor();
            if (travelDirection == Direction.UP && reqFloor > currentFloor && reqFloor <= primaryFloor){
                if (req.isInternalRequest()
                        || (!req.isInternalRequest() && req.getRequestDirection() == Direction.UP)){
                    if (candidate == null || reqFloor < candidate){
                        candidate = reqFloor;
                    }
                }
            } else if (travelDirection == Direction.DOWN && reqFloor < currentFloor
                    && reqFloor >= primaryFloor){
                if (req.isInternalRequest()
                        ||(!req.isInternalRequest() && req.getRequestDirection() == Direction.DOWN)){
                    if(candidate == null || reqFloor > candidate){
                        candidate = reqFloor;
                    }
                }
            }
        }
        return (candidate != null) ? candidate : primaryFloor;
    }
}
