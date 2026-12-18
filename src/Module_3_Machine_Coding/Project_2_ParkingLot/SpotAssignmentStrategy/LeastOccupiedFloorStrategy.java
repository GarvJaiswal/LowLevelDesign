package Module_3_Machine_Coding.Project_2_ParkingLot.SpotAssignmentStrategy;


import Module_3_Machine_Coding.Project_2_ParkingLot.models.Floor;
import Module_3_Machine_Coding.Project_2_ParkingLot.models.Gate;
import Module_3_Machine_Coding.Project_2_ParkingLot.models.ParkingLot;
import Module_3_Machine_Coding.Project_2_ParkingLot.models.ParkingSpot;
import Module_3_Machine_Coding.Project_2_ParkingLot.models.enums.VehicleType;

import java.util.Comparator;
import java.util.Optional;

/**
 * The busy-day choice: send the vehicle to the open floor with the MOST free spots of its type, so
 * arrivals spread across floors (and ramps) instead of queueing for the ground floor.
 * Ties go to the lower floor.
 */
public class LeastOccupiedFloorStrategy implements SlotAssignmentStrategy {
    @Override
    public Optional<ParkingSpot> assignSlot(
            ParkingLot parkingLot,
            VehicleType vehicleType,
            Gate entryGate) {

        Optional<Floor> bestFloor = parkingLot.getFloors().stream()
                .filter(floor -> floor.isOpen() && floor.countAvailable(vehicleType) > 0)
                .max(Comparator.comparingInt(
                        floor -> Math.toIntExact(floor.countAvailable(vehicleType))
                ));

        return bestFloor.flatMap(floor ->
                floor.getSpots().stream()
                        .filter(spot -> spot.isAvailableFor(vehicleType))
                        .findFirst()
        );
    }
}