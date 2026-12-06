package interfaces;

import entity.ElevatorController;
import entity.Request;


public interface ElevatorAllocator {
    public abstract ElevatorController allocate(Request r);
}
