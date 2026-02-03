package meetingroom.service;

import meetingroom.manager.MeetingRoomManager;
import meetingroom.utils.BookingResult;

import java.util.Scanner;

public class BookingService {

    private final MeetingRoomManager manager;
    private final Scanner scanner;

    public BookingService() {
        this.manager = MeetingRoomManager.getInstance();
        this.scanner = new Scanner(System.in);
    }

    public void handleAddRoom() {
        System.out.print("Enter building name: ");
        String buildingName = scanner.nextLine().trim();

        System.out.print("Enter room name: ");
        String roomName = scanner.nextLine().trim();

        System.out.print("Enter capacity: ");
        String capacityStr = scanner.nextLine().trim();

        try {
            int capacity = Integer.parseInt(capacityStr);
            manager.addRoom(buildingName, roomName, capacity);
        } catch (NumberFormatException e) {
            System.out.println("Invalid capacity. Please enter a number.");
        }
    }

    public void handleBookRoom() {
        System.out.print("Enter room name: ");
        String roomName = scanner.nextLine().trim();

        System.out.print("Enter start time (HH:MM): ");
        String startTime = scanner.nextLine().trim();

        System.out.print("Enter end time (HH:MM): ");
        String endTime = scanner.nextLine().trim();

        System.out.print("Enter person name: ");
        String personName = scanner.nextLine().trim();

        BookingResult result = manager.bookRoom(roomName, startTime, endTime, personName);
        System.out.println(result.getMessage());
    }

    public void handleCancelBooking() {
        System.out.print("Enter room name: ");
        String roomName = scanner.nextLine().trim();

        System.out.print("Enter start time (HH:MM): ");
        String startTime = scanner.nextLine().trim();

        System.out.print("Enter end time (HH:MM): ");
        String endTime = scanner.nextLine().trim();

        manager.cancelBooking(roomName, startTime, endTime);
    }

    public void handleListBookings() {
        System.out.print("Enter room name: ");
        String roomName = scanner.nextLine().trim();

        manager.listBookings(roomName);
    }

    public void handleSuggestRooms() {
        System.out.print("Enter start time (HH:MM): ");
        String startTime = scanner.nextLine().trim();

        System.out.print("Enter end time (HH:MM): ");
        String endTime = scanner.nextLine().trim();

        System.out.print("Enter minimum capacity: ");
        String capacityStr = scanner.nextLine().trim();

        try {
            int minCapacity = Integer.parseInt(capacityStr);
            manager.suggestRooms(startTime, endTime, minCapacity);
        } catch (NumberFormatException e) {
            System.out.println("Invalid capacity. Please enter a number.");
        }
    }

    public void handleListAllRooms() {
        manager.listAllRooms();
    }

    public void runSampleCommands() {
        System.out.println("\n=== Running Sample Commands ===\n");

        // Add rooms
        manager.addRoom("BuildingA", "BoardRoom", 10);
        manager.addRoom("BuildingA", "HuddleRoom", 4);
        manager.addRoom("BuildingB", "ConfRoom1", 20);

        System.out.println();

        // Book rooms
        manager.bookRoom("BoardRoom", "09:00", "11:00", "Alice");
        manager.bookRoom("BoardRoom", "10:00", "12:00", "Bob");
        manager.bookRoom("HuddleRoom", "10:00", "11:00", "Charlie");
        manager.bookRoom("ConfRoom1", "14:00", "15:00", "Dave");

        System.out.println();

        // Suggest rooms
        manager.suggestRooms("09:00", "11:00", 3);
        manager.suggestRooms("10:00", "12:00", 15);

        System.out.println();

        // Cancel booking
        manager.cancelBooking("BoardRoom", "09:00", "11:00");

        System.out.println();

        // List bookings
        manager.listBookings("BoardRoom");

        System.out.println("\n=== Sample Commands Completed ===");
    }

    public void closeScanner() {
        scanner.close();
    }
}