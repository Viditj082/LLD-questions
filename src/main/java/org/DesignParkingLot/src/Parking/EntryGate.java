package Parking;
import Vehicle.Vehicle;
import java.util.UUID;
public class EntryGate {

    public String gateId;
    public Ticket generateTicket(Vehicle vehicle)
    {
        if(!ParkingLot.getParkingLotInstance().isParkingSpaceAvailable(vehicle))
            return null;

        ParkingSpace parkingSpace = ParkingLot.getParkingLotInstance().parkVehicle(vehicle);
        if(parkingSpace == null)
            return null;
        return new Ticket(UUID.randomUUID().toString(), vehicle, parkingSpace);
    }

}
