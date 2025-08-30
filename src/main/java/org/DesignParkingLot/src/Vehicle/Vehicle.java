package Vehicle;
import Vehicle.VehicleType;
public class Vehicle {

    private String vehicleNumber;
    private String brand;
    private VehicleType vehicleType;

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public Vehicle(String vehicleNumber, String brand, VehicleType vehicleType) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.vehicleType = vehicleType;
    }

}
