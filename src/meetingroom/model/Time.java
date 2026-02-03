package meetingroom.model;

public class Time implements Comparable<Time> {
    private final int hours;
    private final int minutes;

    public Time(int hours, int minutes) {
        if (hours < 0 || hours > 23 || minutes < 0 || minutes > 59) {
            throw new IllegalArgumentException("Invalid time format");
        }
        this.hours = hours;
        this.minutes = minutes;
    }

    // To convert given time (from string "HH:MM") to direct Time object
    public static Time parse(String time) {
        String[] parts = time.split(":");
        return new Time(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
    }

    public int getHours() {
        return hours;
    }

    public int getMinutes() {
        return minutes;
    }

    public int toMinutes() {
        return hours * 60 + minutes;
    }

    public boolean isBefore(Time other) {
        return this.toMinutes() < other.toMinutes();
    }

    public boolean isAfter(Time other) {
        return this.toMinutes() > other.toMinutes();
    }

    public boolean equals(Time other) {
        return this.toMinutes() == other.toMinutes();
    }

    // To sort times in ASC order.
    @Override
    public int compareTo(Time other) {
        return Integer.compare(this.toMinutes(), other.toMinutes());
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d", hours, minutes);
    }

}