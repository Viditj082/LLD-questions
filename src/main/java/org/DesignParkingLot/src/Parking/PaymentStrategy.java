package Parking;
import Vehicle.Vehicle;
public abstract class PaymentStrategy {

    private double bikeCharges;
    private double carCharges;
    private double truckCharges;
    public abstract double calculateCost(Ticket t);

    public double getBikeCharges() {
        return bikeCharges;
    }

    public void setBikeCharges(double bikeCharges) {
        this.bikeCharges = bikeCharges;
    }

    public double getCarCharges() {
        return carCharges;
    }

    public void setCarCharges(double carCharges) {
        this.carCharges = carCharges;
    }

    public double getTruckCharges() {
        return truckCharges;
    }

    public void setTruckCharges(double truckCharges) {
        this.truckCharges = truckCharges;
    }

    protected double getChargeType(Vehicle v){
        return switch (v.getVehicleType()) {
            case CAR -> carCharges;
            case BIKE -> bikeCharges;
            case TRUCK -> truckCharges;
        };

    }
}
