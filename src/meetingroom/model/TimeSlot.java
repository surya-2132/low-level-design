package meetingroom.model;

public class TimeSlot {
    private final Time startTime;
    private final Time endTime;

    public TimeSlot(Time startTime, Time endTime) {
        if (startTime.isAfter(endTime) || startTime.equals(endTime)) {
            throw new IllegalArgumentException("Start time must be before end time");
        }
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public Time getStartTime() {
        return startTime;
    }

    public Time getEndTime() {
        return endTime;
    }

    // Check if this time slot overlaps with another
    public boolean overlaps(TimeSlot other) {
        // Two slots overlap if one starts before the other ends
        return !(this.endTime.isBefore(other.startTime) || this.endTime.equals(other.startTime) ||
                other.endTime.isBefore(this.startTime) || other.endTime.equals(this.startTime));
    }

    // Find the next available time if there's an overlap within 30 minutes
    public Time getNextAvailableTime(TimeSlot other) {
        if (this.overlaps(other)) {
            int thisEnd = this.endTime.toMinutes();
            int otherEnd = other.endTime.toMinutes();
            int laterEnd = Math.max(thisEnd, otherEnd);
            return new Time(laterEnd / 60, laterEnd % 60);
        }
        return null;
    }

    @Override
    public String toString() {
        return startTime + " - " + endTime;
    }
}