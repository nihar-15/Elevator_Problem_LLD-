package entity;

import java.util.TreeSet;


public class ElevatorController {
    Elevator elevator ; 
    TreeSet<Integer> upwardRequests = new TreeSet<>();
    TreeSet<Integer> downwardRequests = new TreeSet<>();

    public ElevatorController(Elevator e) {
        this.elevator = e;
    }
      
    public int getFloor(){
        return elevator.getFloor();
    }
    
    public int getElevatorId(){
        return this.elevator.getId();
    }

    public Elevator getElevatorStatus() {
        return elevator;
    }

    public String  getDirectionOfMovement(){
        return "UP";
    }

    public void addRequest(Request request){
            serveTheFloor(request.getFloor(), false);
            if(request.getFloor() >= elevator.getFloor()){
                upwardRequests.add(request.getFloor());
            }else{
                downwardRequests.add(request.getFloor());
            }
    }

    public void serveTheFloor(int floor , boolean isAdd){
        System.out.println("We reached the floor " + floor + "opening the gate");
        if(!isAdd){
          if(upwardRequests.contains(floor)){
            upwardRequests.remove(floor);
          }
          if(downwardRequests.contains(floor)){
            downwardRequests.remove(floor);
          }
    }else{
        System.out.println("A new request has been added.ENtered the lift");
        }
    }


    
    
}
