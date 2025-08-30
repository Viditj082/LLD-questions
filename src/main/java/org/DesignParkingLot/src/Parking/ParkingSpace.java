package Parking;
import Vehicle.Vehicle;

public class ParkingSpace {

    private String parkingSpaceId;

    private ParkingSpaceType parkingSpaceType;
    private boolean isEmpty;
    private Vehicle parkedVehicle;

    public boolean isEmpty() {
        return isEmpty;
    }

    public void setEmpty(boolean empty) {
        isEmpty = empty;
    }


    public ParkingSpace(String parkingSpaceId, ParkingSpaceType parkingSpaceType) {
        this.parkingSpaceId = parkingSpaceId;
        this.parkingSpaceType = parkingSpaceType;
        this.isEmpty = false;
        this.parkedVehicle = null;
    }

    public ParkingSpaceType getParkingSpaceType() {
        return parkingSpaceType;
    }

    public void setParkingSpaceType(ParkingSpaceType parkingSpaceType) {
        this.parkingSpaceType = parkingSpaceType;
    }

    public void parkVehicle(Vehicle v)
    {
        this.isEmpty = true;
        this.parkedVehicle = v;
    }

    public void freeSpace()
    {
        this.isEmpty = true;
        this.parkedVehicle = null;
    }
}
