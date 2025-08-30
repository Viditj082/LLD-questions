package Parking;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.TimeUnit;
import Parking.PaymentStrategy;
import java.sql.Timestamp;
public class DayPaymentStrategy extends PaymentStrategy {

    public DayPaymentStrategy() {
        this.setBikeCharges(100);
        this.setCarCharges(200);
        this.setTruckCharges(300);
    }

    @Override
    public double calculateCost(Ticket ticket) {

        long days = new Timestamp(System.currentTimeMillis()).getTime() - ticket.entryTime.getTime();
        return days * getChargeType(ticket.vehicle);
    }
}
