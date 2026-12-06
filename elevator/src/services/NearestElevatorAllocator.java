package services;

import entity.ElevatorController;
import entity.Request;
import interfaces.ElevatorAllocator;
import java.util.List;

public class NearestElevatorAllocator implements ElevatorAllocator {

    List<ElevatorController> controllers ;

    public NearestElevatorAllocator(List<ElevatorController> controllers) {
        this.controllers = controllers;
    }

    
    
    @Override 
    public ElevatorController allocate(Request request){
        int floor = request.getFloor();
        int nearestElevatorId = 1000 ;
        ElevatorController controller = controllers.get(0);
        for(ElevatorController ele : controllers){
                if(Math.abs(ele.getFloor() - floor) < nearestElevatorId){
                    nearestElevatorId = ele.getElevatorId();
                    controller = ele;
                }
        }
     return controller;
    }
}
