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
            System.out.println("PASS  " + name + " (IllegalArgumentException)");
            passed++;
        } catch (RuntimeException e) {
            System.out.println("FAIL  " + name + " (unexpected " + e.getClass().getSimpleName() + ")");
            failed++;
        }
    }

    static void same(String name, double actual, double expected) {
        check(name, Math.abs(actual - expected) < 0.001);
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
        expectError("blank plate", () ->
                lot1.park(new Vehicle("   ", Vehicle.VehicleType.CAR), 8));
        Ticket afterBlankPlate = lot1.park(new Vehicle("CAR-1", Vehicle.VehicleType.CAR), 8);
        check("blank plate rejection leaves slot and ticket sequence unchanged",
                afterBlankPlate.getSlotId() == 2 && afterBlankPlate.getTicketId() == 1);

        ParkingLot lot2 = new ParkingLot(List.of(
                new Slot(1, Vehicle.VehicleType.CAR),
                new Slot(2, Vehicle.VehicleType.CAR)), new HourlyFee());
        Vehicle duplicate = new Vehicle("CAR-2", Vehicle.VehicleType.CAR);
        lot2.park(duplicate, 8);
        expectError("duplicate plate", () -> lot2.park(duplicate, 9));
        Ticket afterDuplicate = lot2.park(new Vehicle("CAR-3", Vehicle.VehicleType.CAR), 9);
        check("duplicate rejection leaves slot and ticket sequence unchanged",
                afterDuplicate.getSlotId() == 2 && afterDuplicate.getTicketId() == 2);

        ParkingLot lot3 = newLot();
        Ticket bike3 = lot3.park(new Vehicle("BIKE-1", Vehicle.VehicleType.BIKE), 8);
        expectError("no free slot for vehicle type", () ->
                lot3.park(new Vehicle("BIKE-2", Vehicle.VehicleType.BIKE), 9));
        lot3.unpark(bike3.getTicketId(), 9);
        Ticket afterFullLot = lot3.park(new Vehicle("BIKE-2", Vehicle.VehicleType.BIKE), 10);
        check("full-lot rejection does not register plate or alter slot",
                afterFullLot.getSlotId() == 1 && afterFullLot.getTicketId() == 2);

        ParkingLot lot4 = newLot();
        expectError("unknown ticket", () -> lot4.unpark(999, 10));
        Ticket afterUnknownTicket = lot4.park(new Vehicle("CAR-4", Vehicle.VehicleType.CAR), 10);
        check("unknown ticket rejection leaves lot and ticket sequence unchanged",
                afterUnknownTicket.getSlotId() == 2 && afterUnknownTicket.getTicketId() == 1);

        ParkingLot lot5 = newLot();
        Ticket ticket5 = lot5.park(new Vehicle("CAR-5", Vehicle.VehicleType.CAR), 10);
        expectError("exit before entry", () -> lot5.unpark(ticket5.getTicketId(), 9));
        expectError("failed unpark keeps slot occupied", () ->
                lot5.park(new Vehicle("CAR-CHECK", Vehicle.VehicleType.CAR), 11));
        same("rejected early exit preserves ticket", lot5.unpark(ticket5.getTicketId(), 11), 20);

        ParkingLot lot7 = newLot();
        Ticket bikeTicket = lot7.park(new Vehicle("BIKE-7", Vehicle.VehicleType.BIKE), 8);
        check("bike gets bike slot", bikeTicket.getSlotId() == 1);
        check("bike ticket has correct plate", bikeTicket.getPlate().equals("BIKE-7"));
        same("bike fee for two hours = 20", lot7.unpark(bikeTicket.getTicketId(), 10), 20);

        ParkingLot lot10 = newLot();
        Ticket carTicket = lot10.park(new Vehicle("CAR-10", Vehicle.VehicleType.CAR), 12);
        check("car gets car slot", carTicket.getSlotId() == 2);
        same("minimum car fee = 20", lot10.unpark(carTicket.getTicketId(), 12), 20);

        ParkingLot lot12 = newLot();
        Ticket first = lot12.park(new Vehicle("CAR-12", Vehicle.VehicleType.CAR), 8);
        lot12.unpark(first.getTicketId(), 9);
        Ticket second = lot12.park(new Vehicle("CAR-13", Vehicle.VehicleType.CAR), 10);
        check("released slot can be reused", second.getSlotId() == first.getSlotId());

        System.out.println("\n" + passed + " passed, " + failed + " failed");
    }
}
