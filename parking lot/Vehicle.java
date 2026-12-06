public class Vehicle {
    private String plate;
    private VehicleType type;

    public Vehicle(String plate, VehicleType type){
        this.plate = plate;
        this.type = type;
    }

    public enum VehicleType{
        BIKE,
        CAR
    }

    public String getPlate() {
        return plate;
    }

    public VehicleType getType() {
        return type;
    }
}
