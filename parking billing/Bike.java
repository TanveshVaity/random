public class Bike extends Vehicle {

    public Bike(String numberPlate) {
        super(numberPlate, VehicleType.BIKE);
    }

    @Override
    public double parkingFee(int hours) {
        double fees = 20.0 * hours;

        return Math.max(fees, 30.0);
    }
}