package interfaces;

import entity.ElevatorController;
import entity.Request;

public interface ElevatorAllocator {

    ElevatorController allocate(Request request);
}