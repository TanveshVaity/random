import java.util.List;

public class Main {
    public static void main(String[] args) {
        testHourlyFee();
        testParkingAndUnparking();
        testValidation();
        System.out.println("All tests passed");
    }

    private static void testHourlyFee() {
        HourlyFee fee = new HourlyFee();
        check(fee.fee(Vehicle.VehicleType.BIKE, 1) == 10, "bike hourly fee");
        check(fee.fee(Vehicle.VehicleType.CAR, 3) == 60, "car hourly fee");
        check(fee.fee(Vehicle.VehicleType.BIKE, 0) == 10, "minimum one hour");
    }

    private static void testParkingAndUnparking() {
        Slot bikeSlot = new Slot(1, Vehicle.VehicleType.BIKE);
        Slot carSlot = new Slot(2, Vehicle.VehicleType.CAR);
        ParkingLot lot = new ParkingLot(List.of(bikeSlot, carSlot), new HourlyFee());

        Ticket bikeTicket = lot.park(new Vehicle("BIKE-1", Vehicle.VehicleType.BIKE), 8);
        Ticket carTicket = lot.park(new Vehicle("CAR-1", Vehicle.VehicleType.CAR), 10);

        check(bikeTicket.getSlotId() == 1, "bike slot assignment");
        check(carTicket.getSlotId() == 2, "car slot assignment");
        check(!bikeSlot.isFree() && !carSlot.isFree(), "slots become occupied");
        check(lot.unpark(bikeTicket.getTicketId(), 10) == 20, "bike parking fee");
        check(lot.unpark(carTicket.getTicketId(), 11) == 20, "car minimum parking fee");
        check(bikeSlot.isFree() && carSlot.isFree(), "slots become free");
    }

    private static void testValidation() {
        ParkingLot lot = new ParkingLot(
                List.of(new Slot(1, Vehicle.VehicleType.CAR)), new HourlyFee());
        Vehicle car = new Vehicle("CAR-1", Vehicle.VehicleType.CAR);
        Ticket ticket = lot.park(car, 5);

        expectIllegalArgument(() -> lot.park(car, 6), "duplicate plate");
        expectIllegalArgument(() -> lot.park(new Vehicle(" ", Vehicle.VehicleType.CAR), 6), "blank plate");
        expectIllegalArgument(() -> lot.park(new Vehicle("CAR-2", Vehicle.VehicleType.BIKE), 6), "wrong type or full lot");
        expectIllegalArgument(() -> lot.unpark(999, 6), "unknown ticket");
        expectIllegalArgument(() -> lot.unpark(ticket.getTicketId(), 4), "exit before entry");

        lot.unpark(ticket.getTicketId(), 6);
        check(lot.park(new Vehicle("CAR-2", Vehicle.VehicleType.CAR), 7) != null, "slot reuse");
    }

    private static void check(boolean condition, String testName) {
        if (!condition) {
            throw new AssertionError("Failed: " + testName);
        }
    }

    private static void expectIllegalArgument(Runnable action, String testName) {
        try {
            action.run();
            throw new AssertionError("Failed: " + testName);
        } catch (IllegalArgumentException expected) {
            // Expected validation failure.
        }
    }
}
