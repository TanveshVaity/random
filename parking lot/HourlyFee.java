public class HourlyFee implements FeePolicy{
    public double fee(Vehicle.VehicleType type, int hours){
        int billedHours = Math.max(1, hours);
        switch (type) {
            case BIKE:
                return 10 * billedHours;
            case CAR:
                return 20 * billedHours;
            default:
                throw new IllegalArgumentException();
        }
    }
}
