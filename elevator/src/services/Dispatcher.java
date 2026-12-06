package services;

import entity.ElevatorController;
import entity.Request;
import interfaces.ElevatorAllocator;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Dispatcher {

    private List<ElevatorController> controllers = new ArrayList<>();
    private ElevatorAllocator allocator;

    public Dispatcher() {
        allocator = new NearestElevatorAllocator(controllers);
    }

    public void addElevatorController(ElevatorController controller) {
        controllers.add(controller);
    }

    public Optional<ElevatorController> serveRequest(Request request) {
         ElevatorController controller = allocator.allocate(request);
         controller.addRequest(request);
         return Optional.ofNullable(controller);
    }

}