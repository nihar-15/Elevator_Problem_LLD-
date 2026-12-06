package entity;

import enums.Direction;

public class Request {
    private final int floor;
    private final Direction direction; // Used for external hall calls; IDLE for internal cabin calls
    private final boolean internal;

    private Request(int floor, Direction direction, boolean internal) {
        this.floor = floor;
        this.direction = direction;
        this.internal = internal;
    }

    public static Request external(int floor, Direction direction) {
        if (direction != Direction.UP && direction != Direction.DOWN) {
            throw new IllegalArgumentException("External request direction must be UP or DOWN");
        }
        return new Request(floor, direction, false);
    }

    public static Request internal(int targetFloor) {
        return new Request(targetFloor, Direction.IDLE, true);
    }

    public int getFloor() {
        return floor;
    }

    public Direction getDirection() {
        return direction;
    }

    public boolean isInternal() {
        return internal;
    }
}