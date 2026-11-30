import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<Vehicle> vehicles = new ArrayList<>();

        vehicles.add(new Car("123456"));
        vehicles.add(new Bike("987654"));

        Payment upiPayment = new UpiPayment();
        Payment cashPayment = new CashPayment();

        for (Vehicle vehicle : vehicles) {

            double fees = vehicle.parkingFee(3);

            System.out.println(
                vehicle.getVehicleType() + ": " + fees
            );

            upiPayment.pay(fees);
            cashPayment.pay(fees);
        }
    }
}