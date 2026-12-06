package services;

import entity.ElevatorController;
import entity.Request;
import enums.ElevatorStatus;
import interfaces.ElevatorAllocator;
import java.util.List;

public class NearestElevatorAllocator implements ElevatorAllocator {

    private final List<ElevatorController> controllers;

    public NearestElevatorAllocator(
            List<ElevatorController> controllers) {

        this.controllers = controllers;
    }

    @Override
    public ElevatorController allocate(Request request) {

        ElevatorController nearestController = null;

        int minimumDistance = Integer.MAX_VALUE;

        for (ElevatorController controller : controllers) {

            if (controller.getElevatorStatus().getStatus()
                    == ElevatorStatus.OUT_OF_SERVICE) {
                continue;
            }

            int distance = Math.abs(
                controller.getFloor() - request.getFloor()
            );

            if (distance < minimumDistance) {

                minimumDistance = distance;

                nearestController = controller;
            }
        }

        return nearestController;
    }
}