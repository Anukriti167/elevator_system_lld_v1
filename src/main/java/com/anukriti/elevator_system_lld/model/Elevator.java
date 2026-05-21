package com.anukriti.elevator_system_lld.model;

import com.anukriti.elevator_system_lld.model.command_pattern.ElevatorRequest;
import com.anukriti.elevator_system_lld.model.common_enums.Direction;
import com.anukriti.elevator_system_lld.model.common_enums.ElevatorState;
import com.anukriti.elevator_system_lld.observer.ElevatorObserver;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

@Getter
public class Elevator {
    private int id;
    private int currentFloor;
    @Setter
    private Direction direction;
    private ElevatorState state;
    private List<ElevatorObserver> observers;
    private Queue<ElevatorRequest> requests;

    public Elevator(int id){
        this.id = id;
        this.currentFloor = 1;
        this.direction = Direction.IDLE;
        this.state = ElevatorState.IDLE;
        this.observers = new ArrayList<>();
        this.requests = new LinkedList<>();
    }

    //Add an observer to monitor elevator events
    public void addObserver(ElevatorObserver observer){
        observers.add(observer);
    }

    //Remove an observer
    public void removeObserver(ElevatorObserver observer){
        observers.remove(observer);
    }

    //Notify all observers about a state change
    private void notifyStateChange(ElevatorState state){
        for (ElevatorObserver observer: observers){
            observer.onElevatorStateChange(this, state);
        }
    }

    //Notify all observers about a floor change
    private void notifyFloorChange(int floor){
        for (ElevatorObserver observer: observers){
            observer.onElevatorFloorChange(this, floor);
        }
    }

    //Set a new state for elevator and notify all observers
    public void setState(ElevatorState newState){
        this.state = newState;
        notifyStateChange(newState);
    }

    //Add a new floor request to the queue
    public void addRequest(ElevatorRequest elevatorRequest){
        if(!requests.contains(elevatorRequest)){
            requests.add(elevatorRequest);
        }

        int requestedFloor = elevatorRequest.getFloor();
        //If elevator is idle, determine direction and start moving
        if(state == ElevatorState.IDLE && !requests.isEmpty()){
            if (requestedFloor > currentFloor){
                direction = Direction.UP;
            }else if(requestedFloor < currentFloor){
                direction = Direction.DOWN;
            }
            setState(ElevatorState.MOVING);
        }
    }

    //Move the elevator to the next stop as decided by the scheduling strategy
    public void moveToNextStop(int nextStop){
        //Only move when elevator is moving
        if(state != ElevatorState.MOVING){
            return;
        }
        while (currentFloor != nextStop){
            if (direction == Direction.UP){
                currentFloor++;
            }else if(direction == Direction.DOWN){
                currentFloor--;
            }
            notifyFloorChange(currentFloor);
            if (currentFloor == nextStop){
                completeArrival();
                return;
            }
        }
    }

    //Handle the elevator's arrival at a destination floor
    private void completeArrival() {
        setState(ElevatorState.STOPPED);
        requests.removeIf(request -> request.getFloor() == currentFloor);

        if (requests.isEmpty()){
            direction = Direction.IDLE;
            setState(ElevatorState.IDLE);
        }else {
            setState(ElevatorState.MOVING);
        }
    }

    //Get a list of all destination floors for display purposes
    public List<ElevatorRequest> getDestinationFloors(){
        return new ArrayList<>();
    }
}
