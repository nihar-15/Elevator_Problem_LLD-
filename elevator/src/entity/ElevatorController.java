package entity;

import enums.Direction;
import enums.ElevatorStatus;
import java.util.Collections;
import java.util.TreeSet;

public class ElevatorController {

    private final Elevator elevator;

    private final TreeSet<Integer> upwardRequests = new TreeSet<>();

    private final TreeSet<Integer> downwardRequests =
            new TreeSet<>(Collections.reverseOrder());

    private Direction currentDirection = Direction.IDLE;

    public ElevatorController(Elevator elevator) {
        this.elevator = elevator;
    }

    public int getFloor() {
        return elevator.getFloor();
    }

    public int getElevatorId() {
        return elevator.getId();
    }

    public Elevator getElevatorStatus() {
        return elevator;
    }

    public Direction getDirectionOfMovement() {
        return currentDirection;
    }

    public void addRequest(Request request) {

        if (elevator.getStatus() == ElevatorStatus.OUT_OF_SERVICE) {
            throw new IllegalStateException(
                "Cannot assign request to an out-of-service elevator"
            );
        }

        int requestedFloor = request.getFloor();
        int currentFloor = elevator.getFloor();

        System.out.println(
            "\nElevator " + elevator.getId()
            + " received request for floor " + requestedFloor
        );

        if (requestedFloor == currentFloor) {
            serveTheFloor(requestedFloor);
            return;
        }

        if (requestedFloor > currentFloor) {
            upwardRequests.add(requestedFloor);
        } else {
            downwardRequests.add(requestedFloor);
        }
    }

    public void processRequests() {

        while (!upwardRequests.isEmpty()
                || !downwardRequests.isEmpty()) {

            if (!upwardRequests.isEmpty()) {

                currentDirection = Direction.UP;

                while (!upwardRequests.isEmpty()) {

                    int nextFloor = upwardRequests.first();

                    elevator.moveToFloor(nextFloor);

                    serveTheFloor(nextFloor);

                    upwardRequests.remove(nextFloor);
                }
            }

            if (!downwardRequests.isEmpty()) {

                currentDirection = Direction.DOWN;

                while (!downwardRequests.isEmpty()) {

                    int nextFloor = downwardRequests.first();

                    elevator.moveToFloor(nextFloor);

                    serveTheFloor(nextFloor);

                    downwardRequests.remove(nextFloor);
                }
            }
        }

        currentDirection = Direction.IDLE;

        System.out.println(
            "Elevator " + elevator.getId()
            + " is now IDLE at floor " + elevator.getFloor()
        );
    }

    private void serveTheFloor(int floor) {

        System.out.println(
            "\nElevator " + elevator.getId()
            + " reached floor " + floor
        );

        elevator.openDoor();

        System.out.println(
            "Passengers can enter/exit at floor " + floor
        );

        elevator.closeDoor();
    }
}