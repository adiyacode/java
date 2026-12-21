package hotel.model;

/** A hotel room that can be occupied by one guest at a time. */
public class Room {

    private int number;
    private String type;
    private double pricePerNight;
    private boolean occupied;

    public Room() {
        this.number = 1;
        this.type = "Standard";
        this.pricePerNight = 100.0;
        this.occupied = false;
    }

    // this() sets valid defaults first, so a value rejected by a setter
    // never leaves the object in an invalid state.
    public Room(int number, String type, double pricePerNight, boolean occupied) {
        this();
        this.setNumber(number);
        this.setType(type);
        this.setPricePerNight(pricePerNight);
        this.setOccupied(occupied);
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        if (number > 0) {
            this.number = number;
        } else {
            System.out.println("Invalid room number: " + number);
        }
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        if (type != null && !type.isBlank()) {
            this.type = type;
        } else {
            System.out.println("Room type cannot be empty");
        }
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(double pricePerNight) {
        if (pricePerNight > 0) {
            this.pricePerNight = pricePerNight;
        } else {
            System.out.println("Invalid price: " + pricePerNight);
        }
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    /** Returns the price of staying in this room for the given number of nights. */
    public double calculateCost(int nights) {
        return pricePerNight * nights;
    }

    /** Marks the room as occupied. Returns false if it is already taken. */
    public boolean checkIn() {
        if (occupied) {
            return false;
        }
        occupied = true;
        return true;
    }

    /** Makes the room free again. */
    public void checkOut() {
        occupied = false;
    }

    public String describe() {
        String status = occupied ? "occupied" : "free";
        return String.format("Room %d | %s | $%.2f per night | %s",
                number, type, pricePerNight, status);
    }
}
