package entity;

import enums.ElevatorStatus;

public class Elevator {

    private final int id;
    private int floor;
    private ElevatorStatus status;

    public Elevator(int id, int floor, ElevatorStatus status) {
        if (id < 0 || floor < 0) {
            throw new IllegalArgumentException(
                "Elevator ID and floor cannot be negative"
            );
        }

        this.id = id;
        this.floor = floor;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public int getFloor() {
        return floor;
    }

    public ElevatorStatus getStatus() {
        return status;
    }

    public void moveToFloor(int targetFloor) {
        if (status == ElevatorStatus.OUT_OF_SERVICE) {
            throw new IllegalStateException(
                "Elevator " + id + " is out of service"
            );
        }

        status = ElevatorStatus.MOVING;

        while (floor != targetFloor) {
            if (floor < targetFloor) {
                floor++;
            } else {
                floor--;
            }

            System.out.println(
                "Elevator " + id + " moving to floor " + floor
            );
        }

        status = ElevatorStatus.IDLE;
    }

    public void openDoor() {
        System.out.println("Elevator " + id + ": Door opened");
    }

    public void closeDoor() {
        System.out.println("Elevator " + id + ": Door closed");
    }

    public void setStatus(ElevatorStatus status) {
        this.status = status;
    }
}