package Parking;
import java.util.*;
import Vehicle.Vehicle;
public class ParkingLot {
    public final String name = "ParkingLot";
    public final String address = "India";
    public List<Floor> floors;
    public List<EntryGate> entryGates;
    public List<ExitGate> exitGates;

    private static ParkingLot parkingLot;
    private ParkingLot() {

        this.floors = new ArrayList<>();
        this.entryGates = new ArrayList<>();
        this.exitGates = new ArrayList<>();
    }

    public static ParkingLot getParkingLotInstance() {

    if (parkingLot == null) {
            parkingLot = new ParkingLot();
        }
        return parkingLot;
    }

    public Boolean isParkingSpaceAvailable(Vehicle vehicleToPark) {
        for (Floor floor : floors) {
            if (floor.canParkVehicle(vehicleToPark)) {
                return true;
            }
        }
        return false;
    }

    public ParkingSpace parkVehicle(Vehicle vehicleToPark) {

        for (Floor floor : floors) {
            if (floor.canParkVehicle(vehicleToPark)) {
                return floor.parkVehicle(vehicleToPark);
            }
        }
        return null;
    }

}
