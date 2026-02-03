package meetingroom.model;

import meetingroom.model.Room;
import meetingroom.model.TimeSlot;

public class Booking implements Comparable<Booking> {
    private final Room room;
    private final TimeSlot timeSlot;
    private final String personName; //booking person / owner

    public Booking(Room room, TimeSlot timeSlot, String personName) {
        this.room = room;
        this.timeSlot = timeSlot;
        this.personName = personName;
    }

    public Room getRoom() {
        return room;
    }

    public TimeSlot getTimeSlot() {
        return timeSlot;
    }

    public String getPersonName() {
        return personName;
    }

    // Sorts bookings by their start time in ASC order
    @Override
    public int compareTo(Booking other) {
        return this.timeSlot.getStartTime().compareTo(other.timeSlot.getStartTime());
    }

    @Override
    public String toString() {
        return String.format("%s (%s) booked by %s",
                room.getName(), timeSlot, personName);
    }
}