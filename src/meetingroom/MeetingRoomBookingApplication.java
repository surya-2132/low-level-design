package meetingroom;

import meetingroom.service.BookingService;
import java.util.Scanner;

public class MeetingRoomBookingApplication {

    public static void main(String[] args) {
        BookingService bookingService = new BookingService();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("Meeting Room Booking System");
        System.out.println("=================================\n");

        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    bookingService.handleAddRoom();
                    break;
                case "2":
                    bookingService.handleBookRoom();
                    break;
                case "3":
                    bookingService.handleCancelBooking();
                    break;
                case "4":
                    bookingService.handleListBookings();
                    break;
                case "5":
                    bookingService.handleSuggestRooms();
                    break;
                case "6":
                    bookingService.handleListAllRooms();
                    break;
                case "7":
                    bookingService.runSampleCommands();
                    break;
                case "8":
                    System.out.println("\nThank you for using Meeting Room Booking System!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            if (running) {
                System.out.println();
            }
        }

        scanner.close();
        bookingService.closeScanner();
    }

    private static void printMenu() {
        System.out.println("\n--- Menu ---");
        System.out.println("1. Add Room (ADD_ROOM)");
        System.out.println("2. Book Room (BOOK)");
        System.out.println("3. Cancel Booking (CANCEL)");
        System.out.println("4. List Bookings (LIST_BOOKINGS)");
        System.out.println("5. Suggest Rooms (SUGGEST)");
        System.out.println("6. List All Rooms");
        System.out.println("7. Run Sample Commands");
        System.out.println("8. Exit");
        System.out.print("\nEnter your choice: ");
    }
}



