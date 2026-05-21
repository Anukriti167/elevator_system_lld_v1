package com.anukriti.elevator_system_lld.strategy;

import com.anukriti.elevator_system_lld.model.Elevator;
import com.anukriti.elevator_system_lld.model.command_pattern.ElevatorRequest;
import com.anukriti.elevator_system_lld.model.common_enums.Direction;

import java.util.PriorityQueue;
import java.util.Queue;

public class ScanSchedulingStrategy implements SchedulingStrategy{
    @Override
    public int getNextStop(Elevator elevator) {
        //Retrive current direction and floor
        Direction elevatorDirection = elevator.getDirection();
        int currentFloor = elevator.getCurrentFloor();
        Queue<ElevatorRequest> requests = elevator.getRequests();

        //If no requests
        if (requests.isEmpty()) return currentFloor;

        //PriorityQueue to handle requests in up and down directions
        PriorityQueue<ElevatorRequest> upQueue = new PriorityQueue<>(); //min heap: upward
        PriorityQueue<ElevatorRequest> downQueue = new PriorityQueue<>(
                (a, b) -> Integer.compare(b.getFloor(), a.getFloor())
        ); //max heap: downward

        //Categorize request based on their relative position to the current floor
        while (!requests.isEmpty()){
            ElevatorRequest elevatorRequest = requests.poll();
            int floor = elevatorRequest.getFloor();
            if (floor > currentFloor){
                upQueue.add(elevatorRequest);
            }else {
                downQueue.add(elevatorRequest);
            }
        }

        //When elevator is idle
        if (elevatorDirection == Direction.IDLE){
            int nearestUpwardRequest = upQueue.isEmpty()? -1 : upQueue.peek().getFloor();
            int nearestDownwardRequest = downQueue.isEmpty()? -1: downQueue.peek().getFloor();

            if(nearestUpwardRequest == -1){
                elevator.setDirection(Direction.DOWN);
                return downQueue.poll().getFloor();
            } else if (nearestDownwardRequest == -1){
                elevator.setDirection(Direction.UP);
                return upQueue.poll().getFloor();
            } else {
              if (Math.abs(nearestUpwardRequest - currentFloor) 
                      < Math.abs(nearestDownwardRequest - currentFloor)){
                  elevator.setDirection(Direction.UP);
                  return upQueue.poll().getFloor();
              }else {
                  elevator.setDirection(Direction.DOWN);
                  return downQueue.poll().getFloor();
              }
            }
        }
        
        //Handle movement in Up direction
        if (elevatorDirection == Direction.UP){
            return !upQueue.isEmpty()? upQueue.poll().getFloor() 
                    : switchDirection(elevator, downQueue);
        }
        //Handle movement in Down direction
        else{
            return !downQueue.isEmpty()? downQueue.poll().getFloor()
                    : switchDirection(elevator, upQueue);
        }
    }

    //Helper method to switch the elevator's direction when no further requests
    //exist in the current direction
    private int switchDirection(Elevator elevator, PriorityQueue<ElevatorRequest> requestQueue) {
        elevator.setDirection(elevator.getDirection() == Direction.UP
                ? Direction.DOWN
                : Direction.UP);
        return requestQueue.isEmpty() ? elevator.getCurrentFloor()
                : requestQueue.poll().getFloor();
    }
}
