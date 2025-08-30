package Parking;
import Vehicle.Vehicle;
import java.util.Date;
import java.sql.Timestamp;

public class Ticket {

    public String ticketId;
    public Vehicle vehicle;
    public ParkingSpace parkingSpace;
    public Timestamp entryTime;
    public Ticket(String ticketId, Vehicle vehicle, ParkingSpace parkingSpace) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.parkingSpace = parkingSpace;
        this.entryTime = new Timestamp(System.currentTimeMillis());
    }

}
