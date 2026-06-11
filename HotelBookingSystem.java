import java.util.ArrayList;
import java.util.Scanner;

class Room {
    int roomNo;
    String type;
    boolean isBooked;

    Room(int roomNo, String type) {
        this.roomNo = roomNo;
        this.type = type;
        this.isBooked = false;
    }
}

public class HotelBookingSystem {

    static ArrayList<Room> rooms = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // Initialize rooms
        rooms.add(new Room(101, "Single"));
        rooms.add(new Room(102, "Double"));
        rooms.add(new Room(103, "Suite"));
        rooms.add(new Room(104, "Single"));
        rooms.add(new Room(105, "Double"));

        while (true) {
            System.out.println("\n--- Hotel Booking System ---");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    viewRooms();
                    break;
                case "2":
                    bookRoom();
                    break;
                case "3":
                    cancelBooking();
                    break;
                case "4":
                    System.out.println("Thank you!");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    static void viewRooms() {
        System.out.println("\nAvailable Rooms:");
        boolean available = false;

        for (Room room : rooms) {
            if (!room.isBooked) {
                System.out.println("Room " + room.roomNo + " - " + room.type);
                available = true;
            }
        }

        if (!available) {
            System.out.println("No rooms available.");
        }
    }

    static void bookRoom() {
        try {
            System.out.print("Enter room number to book: ");
            int roomNo = Integer.parseInt(scanner.nextLine());

            for (Room room : rooms) {
                if (room.roomNo == roomNo) {
                    if (!room.isBooked) {
                        room.isBooked = true;
                        System.out.println("Room booked successfully!");
                    } else {
                        System.out.println("Room already booked.");
                    }
                    return;
                }
            }

            System.out.println("Invalid room number.");

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }

    static void cancelBooking() {
        try {
            System.out.print("Enter room number to cancel: ");
            int roomNo = Integer.parseInt(scanner.nextLine());

            for (Room room : rooms) {
                if (room.roomNo == roomNo) {
                    if (room.isBooked) {
                        room.isBooked = false;
                        System.out.println("Booking cancelled successfully.");
                    } else {
                        System.out.println("Room is not booked.");
                    }
                    return;
                }
            }

            System.out.println("Invalid room number.");

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }
}