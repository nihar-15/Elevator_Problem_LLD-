import entity.Elevator;
import entity.ElevatorController;
import entity.Request;
import enums.Direction;
import enums.ElevatorStatus;
import interfaces.ElevatorAllocator;
import java.util.ArrayList;
import java.util.List;
import services.Dispatcher;
import services.NearestElevatorAllocator;

public class ElevatorSystem {

    public static void main(String[] args) {

        // Step 1: Create elevators

        Elevator elevator1 =
                new Elevator(1, 2, ElevatorStatus.IDLE);

        Elevator elevator2 =
                new Elevator(2, 7, ElevatorStatus.IDLE);

        Elevator elevator3 =
                new Elevator(3, 10, ElevatorStatus.IDLE);


        // Step 2: Create controllers

        ElevatorController controller1 =
                new ElevatorController(elevator1);

        ElevatorController controller2 =
                new ElevatorController(elevator2);

        ElevatorController controller3 =
                new ElevatorController(elevator3);


        // Step 3: Register controllers

        List<ElevatorController> controllers =
                new ArrayList<>();

        controllers.add(controller1);
        controllers.add(controller2);
        controllers.add(controller3);


        // Step 4: Create allocator and dispatcher

        ElevatorAllocator allocator =
                new NearestElevatorAllocator(controllers);

        Dispatcher dispatcher =
                new Dispatcher(controllers, allocator);


        // Step 5: Submit external requests

        dispatcher.serveRequest(
                Request.external(5, Direction.UP)
        );

        dispatcher.serveRequest(
                Request.external(1, Direction.DOWN)
        );

        dispatcher.serveRequest(
                Request.external(9, Direction.UP)
        );

        dispatcher.serveRequest(
                Request.external(4, Direction.DOWN)
        );


        // Step 6: Process all assigned requests

        System.out.println("\n========== PROCESSING REQUESTS ==========");

        dispatcher.processAllRequests();


        // Step 7: Display final elevator positions

        System.out.println("\n========== FINAL ELEVATOR STATUS ==========");

        for (ElevatorController controller : controllers) {

            System.out.println(
                "Elevator ID: " + controller.getElevatorId()
                + " | Floor: " + controller.getFloor()
                + " | Direction: " + controller.getDirectionOfMovement()
                + " | Status: "
                + controller.getElevatorStatus().getStatus()
            );
        }
    }
}