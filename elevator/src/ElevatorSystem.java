
import entity.ElevatorController;
import services.Dispatcher;
import services.NearestElevatorAllocator;
import java.util.*;


public class ElevatorSystem {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        List<ElevatorController> controllers = new ArrayList<>();


        Dispatcher dispatcher = new Dispatcher(new NearestElevatorAllocator(controllers));


    }
}
