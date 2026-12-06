package services;

import entity.ElevatorController;
import entity.Request;
import interfaces.ElevatorAllocator;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Dispatcher {

    private final List<ElevatorController> controllers;

    private final ElevatorAllocator allocator;

    public Dispatcher() {

        this.controllers = new ArrayList<>();

        this.allocator =
                new NearestElevatorAllocator(controllers);
    }

    public Dispatcher(
            List<ElevatorController> controllers,
            ElevatorAllocator allocator) {

        this.controllers = controllers;
        this.allocator = allocator;
    }

    public void addElevatorController(
            ElevatorController controller) {

        controllers.add(controller);
    }

    public Optional<ElevatorController> serveRequest(
            Request request) {

        ElevatorController controller = allocator.allocate(request);

        if (controller == null) {
            System.out.println("No available elevator found");
            return Optional.empty();
        }

        System.out.println(
            "Dispatcher assigned Elevator "
            + controller.getElevatorId()
        );

        controller.addRequest(request);

        return Optional.of(controller);
    }

    public void processAllRequests() {

        for (ElevatorController controller : controllers) {
            controller.processRequests();
        }
    }
}