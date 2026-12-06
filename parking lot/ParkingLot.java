import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
public class ParkingLot {
    private final List<Slot> slots;
    private final FeePolicy feePolicy;
    private final Map<Integer, Ticket> tickets = new HashMap<>();
    private final Set<String> parkedPlates = new HashSet<>();
    private int nextTicketId = 1;

    public ParkingLot(List<Slot> slots, FeePolicy feePolicy) {
        if (slots == null || feePolicy == null) {
            throw new IllegalArgumentException();
        }
        this.slots = slots;
        this.feePolicy = feePolicy;
    }

    public ParkingLot(FeePolicy feePolicy, List<Slot> slots) {
        this(slots, feePolicy);
    }

    public Ticket park(Vehicle vehicle, int entryHour) {
        if (vehicle == null || vehicle.getPlate() == null || vehicle.getPlate().isBlank()
                || vehicle.getType() == null || parkedPlates.contains(vehicle.getPlate())) {
            throw new IllegalArgumentException();
        }

        Slot available = null;
        for (Slot slot : slots) {
            if (slot.accepts(vehicle.getType()) && slot.isFree()) {
                available = slot;
                break;
            }
        }
        if (available == null) {
            throw new IllegalArgumentException();
        }

        Ticket ticket = new Ticket(nextTicketId, available.getId(), vehicle.getPlate(), entryHour);
        available.occupy();
        tickets.put(nextTicketId, ticket);
        parkedPlates.add(vehicle.getPlate());
        nextTicketId++;
        return ticket;
    }

    public double unpark(int ticketId, int exitHour) {
        Ticket ticket = tickets.get(ticketId);
        if (ticket == null || exitHour < ticket.getEntryHour()) {
            throw new IllegalArgumentException();
        }

        Slot slot = null;
        for (Slot candidate : slots) {
            if (candidate.getId() == ticket.getSlotId()) {
                slot = candidate;
                break;
            }
        }
        if (slot == null) {
            throw new IllegalArgumentException();
        }

        double fee = feePolicy.fee(slot.getAcceptedType(), Math.max(1, exitHour - ticket.getEntryHour()));
        slot.release();
        tickets.remove(ticketId);
        parkedPlates.remove(ticket.getPlate());
        return fee;
    }
}
