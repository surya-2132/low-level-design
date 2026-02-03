package meetingroom.manager;

import meetingroom.model.*;
import meetingroom.utils.BookingResult;
import meetingroom.constants.BookingConstants;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

// Singleton manager class for handling all meeting room operations
// Thread-safe implementation using ReadWriteLock
public class MeetingRoomManager {
    private static MeetingRoomManager instance;
    private final Map<String, Building> buildings;
    private final Map<Room, List<Booking>> bookings;
    private final ReadWriteLock lock;

    private MeetingRoomManager() {
        this.buildings = new ConcurrentHashMap<>();
        this.bookings = new ConcurrentHashMap<>();
        this.lock = new ReentrantReadWriteLock();
    }

    // Singleton pattern - ensures single instance across application, Thread-safe with synchronized method
    public static synchronized MeetingRoomManager getInstance() {
        if (instance == null) {
            instance = new MeetingRoomManager();
        }
        return instance;
    }

    //adding new room
    public boolean addRoom(String buildingName, String roomName, int capacity) {
        lock.writeLock().lock();
        try {
            Building building = buildings.computeIfAbsent(buildingName, Building::new);
            boolean added = building.addRoom(roomName, capacity);

            if (added) {
                Room room = building.getRoom(roomName);
                bookings.put(room, Collections.synchronizedList(new ArrayList<>()));
                System.out.println(String.format(BookingConstants.ROOM_ADDED_SUCCESS,
                        roomName, buildingName));
                return true;
            } else {
                System.out.println(String.format(BookingConstants.ROOM_ALREADY_EXISTS,
                        roomName, buildingName));
                return false;
            }
        } finally {
            lock.writeLock().unlock();
        }
    }


    //Book a room for a specific time slot and handling overlap
    public BookingResult bookRoom(String roomName, String startTime, String endTime, String personName) {
        lock.writeLock().lock();
        try {
            //check if room exist
            Room room = findRoom(roomName);
            if (room == null) {
                return new BookingResult(false,
                        String.format(BookingConstants.ROOM_NOT_FOUND, roomName));
            }

            // if room present
            Time start = Time.parse(startTime);
            Time end = Time.parse(endTime);
            TimeSlot requestedSlot = new TimeSlot(start, end);

            List<Booking> roomBookings = bookings.get(room);

            // Check for conflicts
            for (Booking existing : roomBookings) {
                TimeSlot existingSlot = existing.getTimeSlot();

                if (requestedSlot.overlaps(existingSlot)) {

                    Time nextAvailable =
                            existingSlot.getNextAvailableTime(requestedSlot);

                    int diffMinutes =
                            nextAvailable.toMinutes()
                                    - requestedSlot.getStartTime().toMinutes();

                    // if overlaps less than 30 min suggest, suggest timing
                    if (diffMinutes <= BookingConstants.OVERLAP_SUGGESTION_WINDOW_MINUTES) {
                        return new BookingResult(false,
                                String.format(
                                        BookingConstants.BOOKING_FAILED_WITH_SUGGESTION,
                                        roomName, startTime, endTime, nextAvailable
                                ));
                    }
                    // if overlaps EXCEEDS 30 min show failed ot book
                    return new BookingResult(false,
                            String.format(
                                    BookingConstants.BOOKING_FAILED,
                                    roomName, startTime, endTime
                            ));
                }
            }

            // Create booking
            Booking newBooking = new Booking(room, requestedSlot, personName);
            roomBookings.add(newBooking);
            Collections.sort(roomBookings);

            System.out.println(String.format(BookingConstants.BOOKING_CREATED,
                    roomName, startTime, endTime, personName));
            return new BookingResult(true, "Booking successful");

        } catch (Exception e) {
            return new BookingResult(false, "Error: " + e.getMessage());
        } finally {
            lock.writeLock().unlock();
        }
    }


    public boolean cancelBooking(String roomName, String startTime, String endTime) {
        lock.writeLock().lock();
        try {
            Room room = findRoom(roomName);
            if (room == null) {
                System.out.println(String.format(BookingConstants.ROOM_NOT_FOUND, roomName));
                return false;
            }

            Time start = Time.parse(startTime);
            Time end = Time.parse(endTime);
            List<Booking> roomBookings = bookings.get(room);

            boolean removed = roomBookings.removeIf(booking ->
                    booking.getTimeSlot().getStartTime().equals(start) &&
                            booking.getTimeSlot().getEndTime().equals(end)
            );

            if (removed) {
                System.out.println(String.format(BookingConstants.BOOKING_CANCELLED,
                        roomName, startTime, endTime));
                return true;
            } else {
                System.out.println(String.format(BookingConstants.NO_BOOKING_FOUND,
                        roomName, startTime, endTime));
                return false;
            }
        } catch (Exception e) {
            System.out.println("Error cancelling booking: " + e.getMessage());
            return false;
        } finally {
            lock.writeLock().unlock();
        }
    }


    public void listBookings(String roomName) {
        lock.readLock().lock();
        try {
            Room room = findRoom(roomName);
            if (room == null) {
                System.out.println(String.format(BookingConstants.ROOM_NOT_FOUND, roomName));
                return;
            }

            List<Booking> roomBookings = bookings.get(room);

            System.out.println("\nBookings for " + roomName + ":");
            if (roomBookings.isEmpty()) {
                System.out.println(BookingConstants.NO_BOOKINGS);
            } else {
                for (Booking booking : roomBookings) {
                    System.out.println("  " + booking.getTimeSlot() + " - " +
                            booking.getPersonName());
                }
            }
        } finally {
            lock.readLock().unlock();
        }
    }


    //  Suggest available rooms based on time slot and capacity
    public List<Room> suggestRooms(String startTime, String endTime, int minCapacity) {
        lock.readLock().lock();
        try {
            Time start = Time.parse(startTime);
            Time end = Time.parse(endTime);
            TimeSlot requestedSlot = new TimeSlot(start, end);

            List<Room> suggestions = new ArrayList<>();

            for (Building building : buildings.values()) {
                for (Room room : building.getAllRooms()) {
                    if (room.getCapacity() < minCapacity) {
                        continue;
                    }

                    List<Booking> roomBookings = bookings.get(room);
                    boolean isAvailable = true;

                    for (Booking booking : roomBookings) {
                        if (requestedSlot.overlaps(booking.getTimeSlot())) {
                            isAvailable = false;
                            break;
                        }
                    }

                    if (isAvailable) {
                        suggestions.add(room);
                    }
                }
            }

            // Sort by capacity
            suggestions.sort(Comparator.comparingInt(Room::getCapacity));

            System.out.println("\nSuggestions for " + startTime + " - " + endTime +
                    " (Min Capacity: " + minCapacity + "):");
            if (suggestions.isEmpty()) {
                System.out.println(BookingConstants.NO_AVAILABLE_ROOMS);
            } else {
                for (Room room : suggestions) {
                    System.out.println("- " + room.getName() + " (Capacity: " +
                            room.getCapacity() + ")");
                }
            }

            return suggestions;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return new ArrayList<>();
        } finally {
            lock.readLock().unlock();
        }
    }


    public void listAllRooms() {
        lock.readLock().lock();
        try {
            System.out.println("\n=== All Rooms ===");
            if (buildings.isEmpty()) {
                System.out.println("No buildings/rooms added yet.");
                return;
            }

            for (Building building : buildings.values()) {
                System.out.println("\nBuilding: " + building.getName());
                for (Room room : building.getAllRooms()) {
                    System.out.println("  - " + room.getName() +
                            " (Capacity: " + room.getCapacity() + ")");
                }
            }
        } finally {
            lock.readLock().unlock();
        }
    }

    //Helper method to find a room across all buildings
    private Room findRoom(String roomName) {
        for (Building building : buildings.values()) {
            if (building.hasRoom(roomName)) {
                return building.getRoom(roomName);
            }
        }
        return null;
    }
}