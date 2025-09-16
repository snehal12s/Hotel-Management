import java.util.*;

// Room class
class Room {
    private int id;
    private String type;
    private double price;
    private boolean booked;

    public Room(int id, String type, double price) {
        this.id = id;
        this.type = type;
        this.price = price;
        this.booked = false;
    }

    public int getId() { return id; }
    public String getType() { return type; }
    public double getPrice() { return price; }
    public boolean isBooked() { return booked; }

    public void setBooked(boolean booked) {
        this.booked = booked;
    }

    @Override
    public String toString() {
        return "Room ID: " + id + ", Type: " + type + ", Price: " + price +
                ", Status: " + (booked ? "Booked" : "Available");
    }
}

// Booking class
class Booking {
    private String customerName;
    private Room room;

    public Booking(String customerName, Room room) {
        this.customerName = customerName;
        this.room = room;
    }

    public String getCustomerName() { return customerName; }
    public Room getRoom() { return room; }

    @Override
    public String toString() {
        return "Customer: " + customerName + " | " + room.toString();
    }
}

// Main Hotel Booking System
public class HotelBookingSystem {
    private List<Room> rooms = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        HotelBookingSystem system = new HotelBookingSystem();
        system.seedRooms(); // create sample rooms
        system.run();
    }

    // Add some sample rooms
    private void seedRooms() {
        rooms.add(new Room(101, "Single", 1200));
        rooms.add(new Room(102, "Double", 2000));
        rooms.add(new Room(103, "Suite", 5000));
        rooms.add(new Room(104, "Deluxe", 3500));
    }

    // Run the menu loop
    private void run() {
        while (true) {
            System.out.println("\n=== Hotel Booking System ===");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View All Bookings");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine(); // clear buffer
                continue;
            }

            switch (choice) {
                case 1 -> viewRooms();
                case 2 -> bookRoom();
                case 3 -> cancelBooking();
                case 4 -> viewBookings();
                case 5 -> {
                    System.out.println(" Thank you for using Hotel Booking System!");
                    return;
                }
                default -> System.out.println(" Invalid choice. Try again.");
            }
        }
    }

    // View all rooms
    private void viewRooms() {
        System.out.println("\n--- Available Rooms ---");
        for (Room room : rooms) {
            System.out.println(room);
        }
    }

    // Book a room
    private void bookRoom() {
        scanner.nextLine(); // clear buffer
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Room ID to book: ");
        int roomId = scanner.nextInt();

        Room room = findRoomById(roomId);
        if (room != null && !room.isBooked()) {
            room.setBooked(true);
            Booking booking = new Booking(name, room);
            bookings.add(booking);
            System.out.println(" Room booked successfully for " + name);
        } else {
            System.out.println(" Room not available or invalid ID.");
        }
    }

    // Cancel a booking
    private void cancelBooking() {
        scanner.nextLine(); // clear buffer
        System.out.print("Enter your name to cancel booking: ");
        String name = scanner.nextLine();

        Booking found = null;
        for (Booking booking : bookings) {
            if (booking.getCustomerName().equalsIgnoreCase(name)) {
                found = booking;
                break;
            }
        }

        if (found != null) {
            found.getRoom().setBooked(false);
            bookings.remove(found);
            System.out.println(" Booking cancelled for " + name);
        } else {
            System.out.println(" No booking found for " + name);
        }
    }

    // View all bookings
    private void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println(" No bookings yet.");
            return;
        }
        System.out.println("\n--- All Bookings ---");
        for (Booking booking : bookings) {
            System.out.println(booking);
        }
    }

    // Find room by ID
    private Room findRoomById(int roomId) {
        for (Room room : rooms) {
            if (room.getId() == roomId) {
                return room;
            }
        }
        return null;
    }
}
