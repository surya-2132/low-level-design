package bookmyshow.main;
import bookmyshow.services.BookingService;

public class BookMyShow {

    public static void main(String[] args) {
        BookingService bookService = BookingService.getInstance(); //Use a Singleton Pattern
        bookService.initialize();
        bookService.startBookingSession();
    }
}
