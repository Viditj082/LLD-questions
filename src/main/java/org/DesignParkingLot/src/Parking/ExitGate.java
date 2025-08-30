package Parking;

public class ExitGate {

    String gateId;
    public ExitGate(String gateId)
    {
        this.gateId= gateId;
    }

    public void freeParkingSpace(ParkingSpace parkingSpace){
        parkingSpace.freeSpace();
    }

}
