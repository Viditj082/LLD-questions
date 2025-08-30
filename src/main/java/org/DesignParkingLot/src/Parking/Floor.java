package Parking;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import Vehicle.Vehicle;
import Vehicle.VehicleType;
public class Floor {

    private final String floorId;
    Map<ParkingSpaceType, List<ParkingSpace>> parkingSpaces = new HashMap<>();

    private final Map<VehicleType, ParkingSpaceType> parkingSpaceType;

    public Floor(String floorId, Map<ParkingSpaceType, List<ParkingSpace>> parkingSpaces) {
        this.floorId = floorId;
        parkingSpaces.put(ParkingSpaceType.BIKE_PARKING_SPACE, new ArrayList<>());
        parkingSpaces.put(ParkingSpaceType.CAR_PARKING_SPACE, new ArrayList<>());
        parkingSpaces.put(ParkingSpaceType.TRUCK_PARKING_SPACE, new ArrayList<>());

        this.parkingSpaceType = new HashMap<VehicleType, ParkingSpaceType>();
        this.parkingSpaceType.put(VehicleType.BIKE, ParkingSpaceType.BIKE_PARKING_SPACE);
        this.parkingSpaceType.put(VehicleType.CAR, ParkingSpaceType.CAR_PARKING_SPACE);
        this.parkingSpaceType.put(VehicleType.TRUCK, ParkingSpaceType.TRUCK_PARKING_SPACE);
    }

    public Boolean canParkVehicle(Vehicle vehicleToPark)
    {
           for(ParkingSpace parkingSpace: parkingSpaces.get(parkingSpaceType.get(vehicleToPark.getVehicleType())))
           {
               if(parkingSpace.isEmpty())
               {
                   return true;
               }
           }

           return false;
    }

    public ParkingSpace parkVehicle(Vehicle vehicleToPark)
    {
        ParkingSpaceType parkingSpaceType = this.parkingSpaceType.get(vehicleToPark.getVehicleType());
        for(ParkingSpace parkingSpace: parkingSpaces.get(parkingSpaceType))
        {
            if(parkingSpace.isEmpty()){
                parkingSpace.parkVehicle(vehicleToPark);
                return parkingSpace;
            }
        }

        return null;
    }

    public void addParkingSpace(ParkingSpace parkingSpace)
    {
        List<ParkingSpace> list = this.parkingSpaces.get(parkingSpace.getParkingSpaceType());
        list.add(parkingSpace);
        this.parkingSpaces.put(parkingSpace.getParkingSpaceType(), list);
    }

    public void removeParkingSpace(ParkingSpace parkingSpace) {
        List<ParkingSpace> list = this.parkingSpaces.get(parkingSpace.getParkingSpaceType());
        list.remove(parkingSpace);
        this.parkingSpaces.put(parkingSpace.getParkingSpaceType(), list);
    }

}

