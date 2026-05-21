package com.anukriti.elevator_system_lld.model.command_pattern;

import com.anukriti.elevator_system_lld.controller.ElevatorController;
import com.anukriti.elevator_system_lld.model.common_enums.Direction;
import lombok.Getter;

public class ElevatorRequest implements ElevatorCommand{
    private int elevatorId;
    @Getter
    private int floor;
    @Getter
    private Direction requestDirection;
    private ElevatorController elevatorController;
    @Getter
    private boolean isInternalRequest; //Distinguish if it is internal or external request

    public ElevatorRequest(int elevatorId, int floor, boolean isInternalRequest, Direction requestDirection) {
        this.elevatorId = elevatorId;
        this.floor = floor;
        this.isInternalRequest = isInternalRequest;
        this.requestDirection = requestDirection;
        this.elevatorController = new ElevatorController();
    }

    @Override
    public void execute() {
        if (isInternalRequest){
            elevatorController.requestFloor(elevatorId, floor);
        }else {
            elevatorController.requestElevator(elevatorId, floor, requestDirection);
        }
    }
}
