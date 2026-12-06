public interface FeePolicy {
    double fee(Vehicle.VehicleType type, int hours);
}
