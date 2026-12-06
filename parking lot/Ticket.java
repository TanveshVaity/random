public class Ticket {
    private final int ticketId;
    private final int slotId;
    private final String plate;
    private final int entryHour;

    public Ticket(int ticketId, int slotId, String plate, int entryHour) {
        this.ticketId = ticketId;
        this.slotId = slotId;
        this.plate = plate;
        this.entryHour = entryHour;
    }

    public int getTicketId() {
        return ticketId;
    }

    public int getSlotId() {
        return slotId;
    }

    public String getPlate() {
        return plate;
    }

    public int getEntryHour() {
        return entryHour;
    }
}