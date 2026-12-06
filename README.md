# Elevator_Problem_LLD-
Elevator_Problem_LLD  for practicing designing skills. 



Elevator = The physical elevator. It knows its current floor, status, and how to move.
ElevatorController = The brain that controls the elevator. It decides which floor to visit next, manages requests, and tells the elevator when to move.

The Dispatcher is the entry point for incoming elevator requests.

Its responsibilities are:
- Receive an external elevator request.
- Ask the allocator which elevator should handle it.
- Forward the request to the selected elevator controller.
- Handle the case where no elevator is available.

ElevatorAllocator – The selection strategy
Its responsibility is to decide which elevator should serve a request.



what is pending in this project ?
1. Internal requests not implemented 
2. More ElevatorAllocator algorithms should be implemented
3. Use factory design pattern for choosing the allocation algorithm at runtime. 
4. Implement Unit and Integration tests. 


1. External request – Someone outside the elevator wants to use it

2. Internal request – Someone inside the elevator wants to go somewhere

   Internal requests should not go through the Dispatcher or ElevatorAllocator. The passenger is already inside a particular elevator, so that elevator's controller should receive the request directly.
