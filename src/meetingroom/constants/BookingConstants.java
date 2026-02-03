package meetingroom.constants;

public class BookingConstants {

    // Time-related constants for future use or now can validate time object
    public static final int OVERLAP_SUGGESTION_WINDOW_MINUTES = 30;
    public static final int MIN_HOURS = 0;
    public static final int MAX_HOURS = 23;
    public static final int MIN_MINUTES = 0;
    public static final int MAX_MINUTES = 59;

    // Application important Messages
    public static final String ROOM_ADDED_SUCCESS = "Room '%s' added to %s.";
    public static final String ROOM_ALREADY_EXISTS = "Room '%s' already exists in %s.";
    public static final String ROOM_NOT_FOUND = "Room '%s' not found.";
    public static final String BOOKING_CREATED = "Booking Created: %s (%s - %s) for %s";
    public static final String BOOKING_FAILED = "Booking Failed: %s is already booked during %s - %s";
    public static final String BOOKING_FAILED_WITH_SUGGESTION = "Booking Failed: %s is already booked during %s - %s. Room can be booked from %s";
    public static final String BOOKING_CANCELLED = "Booking Cancelled: %s (%s - %s)";
    public static final String NO_BOOKING_FOUND = "No booking found for %s during %s - %s";
    public static final String NO_BOOKINGS = "(No bookings found)";
    public static final String NO_AVAILABLE_ROOMS = "No available rooms found.";

    // Error messages for future use
    public static final String INVALID_TIME_FORMAT = "Invalid time format";
    public static final String INVALID_CAPACITY = "Capacity must be positive";
    public static final String START_TIME_AFTER_END = "Start time must be before end time";

    private BookingConstants() {
        // Private constructor to prevent instantiation
    }
}