public class Slot {
    private final int id;
    private final Vehicle.VehicleType acceptedType;
    private boolean free = true;

    public Slot(int id, Vehicle.VehicleType acceptedType) {
        if (acceptedType == null) {
            throw new IllegalArgumentException();
        }
        this.id = id;
        this.acceptedType = acceptedType;
    }

    public int getId() {
        return id;
    }

    public Vehicle.VehicleType getAcceptedType() {
        return acceptedType;
    }

    public boolean isFree() {
        return free;
    }

    boolean accepts(Vehicle.VehicleType type) {
        return acceptedType == type;
    }

    void occupy() {
        free = false;
    }

    void release() {
        free = true;
    }
}
