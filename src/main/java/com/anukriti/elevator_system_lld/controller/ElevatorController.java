package com.anukriti.elevator_system_lld.controller;

import com.anukriti.elevator_system_lld.model.Elevator;
import com.anukriti.elevator_system_lld.model.Floor;
import com.anukriti.elevator_system_lld.model.command_pattern.ElevatorRequest;
import com.anukriti.elevator_system_lld.model.common_enums.Direction;
import com.anukriti.elevator_system_lld.strategy.ScanSchedulingStrategy;
import com.anukriti.elevator_system_lld.strategy.SchedulingStrategy;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

public class ElevatorController {
    @Getter
    private List<Elevator> elevators;
    @Getter
    private List<Floor> floors;
    @Setter
    private SchedulingStrategy schedulingStrategy;
    @Setter
    private int currentElevator;

    public ElevatorController() {

    }

    public ElevatorController(int numberOfElevator, int numberOfFloors) {
        this.elevators = new ArrayList<>();
        this.floors = new ArrayList<>();
        this.schedulingStrategy = new ScanSchedulingStrategy();

        //Initialize elevators with unique ids
        for(int i = 1; i<= numberOfElevator; i++){
            elevators.add(new Elevator(i));
        }

        //Initialize floors
        for(int i=1; i<=numberOfFloors; i++){
            floors.add(new Floor(i));
        }
    }

    public Elevator getElevatorById(int id){
        for(Elevator elevator: elevators){
            if(elevator.getId() == id) return elevator;
        }
        return null;
    }

    //Handle external elevator request from a specific floor
    public void requestElevator(int elevatorId, int floorNumber, Direction direction) {
        System.out.println("External request: Floor " + floorNumber + ", Direction " + direction);

        Elevator selectElevator = getElevatorById(elevatorId);
        if (selectElevator != null){
            //Add the request to the selected elevators
            selectElevator.addRequest(new ElevatorRequest(elevatorId, floorNumber, false, direction));
            System.out.println("Assigned Elevator " + selectElevator.getId() + " to floor " + floorNumber);
        }else {
            System.out.println("No elevator available for floor " + floorNumber);
        }
    }

    //Handle internal elevator request to a specific floor
    public void requestFloor(int elevatorId, int floorNumber) {
        Elevator elevator = getElevatorById(elevatorId);
        System.out.println("Internal request: Elevator " + elevator.getId() + " to floor " + floorNumber);

        //Determine direction of request
        Direction direction = floorNumber > elevator.getCurrentFloor()
                ? Direction.UP
                : Direction.DOWN;

        //Add the request to the elevator
        elevator.addRequest(new ElevatorRequest(elevatorId, floorNumber, true, direction));
    }

    //Simulation step by moving all elevators
    public void step(){
        for (Elevator elevator: elevators){
            if (!elevator.getRequests().isEmpty()){
                int nextStop = schedulingStrategy.getNextStop(elevator);

                if (elevator.getCurrentFloor() != nextStop){
                    elevator.moveToNextStop(nextStop);
                }
            }
        }
    }
}
