package hotel.model;

/** Connects a guest with a room for a certain number of nights. */
public class Booking {

    private static final int MAX_NIGHTS = 30;
    private static final double VIP_DISCOUNT = 0.10;

    private static int totalBookings = 0;

    private Guest guest;
    private Room room;
    private int nights;
    private double paidAmount;

    /** Creates an empty booking; the guest and the room are set later. */
    public Booking() {
        this.guest = null;
        this.room = null;
        this.nights = 1;
        this.paidAmount = 0.0;
        totalBookings++;
    }

    // this() also increases totalBookings, so the counter is updated in one place.
    public Booking(Guest guest, Room room, int nights, double paidAmount) {
        this();
        this.setGuest(guest);
        this.setRoom(room);
        this.setNights(nights);
        this.setPaidAmount(paidAmount);
    }

    /** Returns how many Booking objects have been created. */
    public static int getTotalBookings() {
        return totalBookings;
    }

    public Guest getGuest() {
        return guest;
    }

    public void setGuest(Guest guest) {
        this.guest = guest;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public int getNights() {
        return nights;
    }

    public void setNights(int nights) {
        if (nights >= 1 && nights <= MAX_NIGHTS) {
            this.nights = nights;
        } else {
            System.out.println("Nights must be from 1 to " + MAX_NIGHTS + ", got: " + nights);
        }
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(double paidAmount) {
        if (paidAmount >= 0) {
            this.paidAmount = paidAmount;
        } else {
            System.out.println("Invalid paid amount: " + paidAmount);
        }
    }

    /** A booking can be used only when both the guest and the room are set. */
    public boolean isComplete() {
        return guest != null && room != null;
    }

    /** A booking is confirmed once it has been paid for. */
    public boolean isConfirmed() {
        return paidAmount > 0;
    }

    /** Returns the total price, including the discount for VIP guests. */
    public double calculateTotal() {
        if (!isComplete()) {
            return 0.0;
        }
        double total = room.calculateCost(nights);
        if (guest.isVip()) {
            total -= total * VIP_DISCOUNT;
        }
        return total;
    }

    /** Takes the payment and checks the guest in. Returns true on success. */
    public boolean confirm() {
        if (!isComplete()) {
            System.out.println("Booking failed: guest or room is not set");
            return false;
        }
        if (isConfirmed()) {
            System.out.println("Booking failed: already confirmed");
            return false;
        }
        if (!guest.isAdult()) {
            System.out.println("Booking failed: guest must be an adult");
            return false;
        }
        if (room.isOccupied()) {
            System.out.println("Booking failed: room " + room.getNumber() + " is occupied");
            return false;
        }

        double total = calculateTotal();
        if (!guest.pay(total)) {
            System.out.println("Booking failed: not enough money");
            return false;
        }

        room.checkIn();
        paidAmount = total;
        System.out.println("Booking confirmed");
        return true;
    }

    /** Returns the money to the guest and frees the room. */
    public boolean cancel() {
        if (!isComplete() || !isConfirmed()) {
            System.out.println("Nothing to cancel: booking is not confirmed");
            return false;
        }
        guest.deposit(paidAmount);
        room.checkOut();
        paidAmount = 0.0;
        System.out.println("Booking cancelled, money returned");
        return true;
    }

    public String describe() {
        if (!isComplete()) {
            return "Booking is empty (guest or room is not set)";
        }
        String status = isConfirmed() ? "confirmed" : "not confirmed";
        return String.format("%s -> room %d | nights: %d | total $%.2f | paid $%.2f | %s",
                guest.getFullName(), room.getNumber(), nights,
                calculateTotal(), paidAmount, status);
    }
}
