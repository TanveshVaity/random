import java.util.List;

public class Main {
    static int passed = 0;
    static int failed = 0;

    static void check(String name, boolean condition) {
        if (condition) {
            System.out.println("PASS  " + name);
            passed++;
        } else {
            System.out.println("FAIL  " + name);
            failed++;
        }
    }

    static void expectError(String name, Runnable code) {
        try {
            code.run();
            System.out.println("FAIL  " + name + " (no exception thrown)");
            failed++;
        } catch (IllegalArgumentException e) {
            System.out.println("PASS  " + name + " -> " + e.getMessage());
            passed++;
        }
    }

    static boolean same(double a, double b) {
        return Math.abs(a - b) < 0.001;
    }

    static ParkingLot newLot() {
        return new ParkingLot(
                List.of(
                        new Slot(1, Vehicle.VehicleType.BIKE),
                        new Slot(2, Vehicle.VehicleType.CAR)),
                new HourlyFee());
    }

    public static void main(String[] args) {
        ParkingLot lot1 = newLot();
        expectError("1 blank plate", () ->
                lot1.park(new Vehicle("   ", Vehicle.VehicleType.CAR), 8));

        ParkingLot lot2 = newLot();
        Vehicle duplicate = new Vehicle("CAR-1", Vehicle.VehicleType.CAR);
        lot2.park(duplicate, 8);
        expectError("2 duplicate plate", () -> lot2.park(duplicate, 9));

        ParkingLot lot3 = newLot();
        lot3.park(new Vehicle("BIKE-1", Vehicle.VehicleType.BIKE), 8);
        expectError("3 no free slot for vehicle type", () ->
                lot3.park(new Vehicle("BIKE-2", Vehicle.VehicleType.BIKE), 9));

        ParkingLot lot4 = newLot();
        expectError("4 unknown ticket", () -> lot4.unpark(999, 10));

        ParkingLot lot5 = newLot();
        Ticket ticket5 = lot5.park(new Vehicle("CAR-5", Vehicle.VehicleType.CAR), 10);
        expectError("5 exit before entry", () -> lot5.unpark(ticket5.getTicketId(), 9));
        expectError("6 failed unpark keeps slot occupied", () ->
                lot5.park(new Vehicle("CAR-CHECK", Vehicle.VehicleType.CAR), 11));

        ParkingLot lot7 = newLot();
        Ticket bikeTicket = lot7.park(new Vehicle("BIKE-7", Vehicle.VehicleType.BIKE), 8);
        check("7 bike gets bike slot", bikeTicket.getSlotId() == 1);
        check("8 bike ticket has correct plate", bikeTicket.getPlate().equals("BIKE-7"));
        check("9 bike fee for two hours = 20", same(lot7.unpark(bikeTicket.getTicketId(), 10), 20));

        ParkingLot lot10 = newLot();
        Ticket carTicket = lot10.park(new Vehicle("CAR-10", Vehicle.VehicleType.CAR), 12);
        check("10 car gets car slot", carTicket.getSlotId() == 2);
        check("11 minimum car fee = 20", same(lot10.unpark(carTicket.getTicketId(), 12), 20));

        ParkingLot lot12 = newLot();
        Ticket first = lot12.park(new Vehicle("CAR-12", Vehicle.VehicleType.CAR), 8);
        lot12.unpark(first.getTicketId(), 9);
        Ticket second = lot12.park(new Vehicle("CAR-13", Vehicle.VehicleType.CAR), 10);
        check("12 released slot can be reused", second.getSlotId() == first.getSlotId());

        System.out.println("\n" + passed + " passed, " + failed + " failed");
    }
}
