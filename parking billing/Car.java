public class Car extends Vehicle {

    public Car(String numberPlate) {
        super(numberPlate, VehicleType.CAR);
    }

    @Override
    public double parkingFee(int hours) {
        return 50.0 * hours;
    }
}