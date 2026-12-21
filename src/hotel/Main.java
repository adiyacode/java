package hotel;

import hotel.model.Booking;
import hotel.model.Guest;
import hotel.model.Room;

import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // Decimal numbers use a dot for both input and output on any computer.
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        Room[] rooms = {
                new Room(101, "Standard", 80.0, false),
                new Room(202, "Deluxe", 150.0, false),
                new Room(303, "Suite", 300.0, true)
        };

        printTitle("1. Array of rooms");
        printRooms(rooms);
        System.out.printf("Average price per night: $%.2f%n", calculateAveragePrice(rooms));

        printTitle("2. No-argument constructor and setters");
        demonstrateSetters();

        printTitle("3. Guests");
        Guest vipGuest = new Guest("Aliya Omarova", 30, 1000.0, true);
        System.out.println("Created in code: " + vipGuest.describe());
        Guest userGuest = readGuest(scanner);
        System.out.println("Created from input: " + userGuest.describe());

        printTitle("4. Guest and room methods");
        demonstrateGuestMethods(userGuest);
        demonstrateRoomMethods(rooms[0]);

        printTitle("5. Booking for a VIP guest");
        Booking vipBooking = new Booking(vipGuest, rooms[1], 3, 0.0);
        demonstrateVipBooking(vipBooking);

        printTitle("6. Booking for the guest from input");
        Booking userBooking = new Booking();
        demonstrateUserBooking(userBooking, userGuest, rooms[0]);

        printTitle("7. Final state");
        printRooms(rooms);
        System.out.println("Total bookings created: " + Booking.getTotalBookings());

        scanner.close();
    }

    private static void printTitle(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }

    private static void printRooms(Room[] rooms) {
        for (Room room : rooms) {
            System.out.println(room.describe());
        }
    }

    private static double calculateAveragePrice(Room[] rooms) {
        double sum = 0;
        for (Room room : rooms) {
            sum += room.getPricePerNight();
        }
        return sum / rooms.length;
    }

    private static void demonstrateSetters() {
        Room room = new Room();
        System.out.println("Before: " + room.describe());

        room.setNumber(404);
        room.setType("Family");
        room.setPricePerNight(room.getPricePerNight() + 20);
        System.out.println("After:  " + room.describe());

        System.out.println("Trying to set the price to -50:");
        room.setPricePerNight(-50);
        System.out.printf("Price is still $%.2f%n", room.getPricePerNight());
    }

    private static Guest readGuest(Scanner scanner) {
        System.out.println("Enter guest data.");
        System.out.print("Full name: ");
        String fullName = scanner.nextLine();
        System.out.print("Age: ");
        int age = readInt(scanner);
        System.out.print("Balance: ");
        double balance = readDouble(scanner);
        System.out.print("VIP (true/false): ");
        boolean vip = readBoolean(scanner);
        return new Guest(fullName, age, balance, vip);
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Please enter a whole number: ");
        }
        return scanner.nextInt();
    }

    private static double readDouble(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            scanner.next();
            System.out.print("Please enter a number: ");
        }
        return scanner.nextDouble();
    }

    private static boolean readBoolean(Scanner scanner) {
        while (!scanner.hasNextBoolean()) {
            scanner.next();
            System.out.print("Please enter true or false: ");
        }
        return scanner.nextBoolean();
    }

    private static void demonstrateGuestMethods(Guest guest) {
        System.out.println("Is adult: " + guest.isAdult());
        guest.deposit(200);
        System.out.printf("Balance after a $200 deposit: $%.2f%n", guest.getBalance());
        System.out.println("Pays $15 for breakfast: " + guest.pay(15));
        System.out.printf("Balance after breakfast: $%.2f%n", guest.getBalance());
    }

    private static void demonstrateRoomMethods(Room room) {
        System.out.printf("Room %d for 5 nights costs $%.2f%n",
                room.getNumber(), room.calculateCost(5));
        System.out.println("First check-in:  " + room.checkIn());
        System.out.println("Second check-in: " + room.checkIn());
        room.checkOut();
        System.out.println("After check-out: " + room.describe());
    }

    private static void demonstrateVipBooking(Booking booking) {
        System.out.println("Before: " + booking.describe());
        booking.confirm();
        System.out.println("After:  " + booking.describe());
        System.out.println("Guest:  " + booking.getGuest().describe());

        booking.cancel();
        System.out.println("After:  " + booking.describe());
        System.out.println("Guest:  " + booking.getGuest().describe());
    }

    private static void demonstrateUserBooking(Booking booking, Guest guest, Room room) {
        System.out.println(booking.describe());
        System.out.println("Is complete: " + booking.isComplete());

        booking.setGuest(guest);
        booking.setRoom(room);
        booking.setNights(2);
        System.out.println(booking.describe());

        booking.confirm();
        System.out.println("Is confirmed: " + booking.isConfirmed());
        System.out.println(booking.describe());
    }
}
