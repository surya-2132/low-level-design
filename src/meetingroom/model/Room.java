package meetingroom.model;

public class Room {
    private final String name;
    private final int capacity;
    private final String buildingName;

    public Room(String name, int capacity, String buildingName) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.name = name;
        this.capacity = capacity;
        this.buildingName = buildingName;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getBuildingName() {
        return buildingName;
    }

    @Override
    public String toString() {
        return String.format("Room: %s, Building: %s, Capacity: %d",
                name, buildingName, capacity);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Room)) return false;
        Room other = (Room) obj;
        return this.name.equals(other.name) && this.buildingName.equals(other.buildingName);
    }

    // rooms behave correctly as KEYS in hash-based collections.
    @Override
    public int hashCode() {
        return (buildingName + "_" + name).hashCode();
    }
}