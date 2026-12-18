package Module_3_Machine_Coding.Project_2_ParkingLot.SpotAssignmentStrategy;

import Module_3_Machine_Coding.Project_2_ParkingLot.models.Gate;
import Module_3_Machine_Coding.Project_2_ParkingLot.models.ParkingLot;
import Module_3_Machine_Coding.Project_2_ParkingLot.models.ParkingSpot;
import Module_3_Machine_Coding.Project_2_ParkingLot.models.enums.VehicleType;

import java.util.Optional;

/**
 * How the entry gate picks a spot. Every strategy must respect the exact-type rule (a vehicle only
 * gets a spot of its own type) and skip closed floors; they differ in WHICH free spot they pick.
 * Empty result = no free spot of that type, and the vehicle is turned away.
 */
public interface SlotAssignmentStrategy {
    Optional<ParkingSpot> assignSlot(ParkingLot parkingLot, VehicleType vehicleType, Gate entryGate);
}