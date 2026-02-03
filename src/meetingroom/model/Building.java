package meetingroom.model;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class Building {
    private final String name;
    private final Map<String, Room> rooms; // <roomName, room>

    public Building(String name) {
        this.name = name;
        this.rooms = new ConcurrentHashMap<>();
    }

    public String getName() {
        return name;
    }

    public synchronized boolean addRoom(String roomName, int capacity) {
        if (rooms.containsKey(roomName)) {
            return false;
        }
        rooms.put(roomName, new Room(roomName, capacity, name));
        return true;
    }

    public Room getRoom(String roomName) {
        return rooms.get(roomName);
    }

    public List<Room> getAllRooms() {
        return new ArrayList<>(rooms.values());
    }

    public boolean hasRoom(String roomName) {
        return rooms.containsKey(roomName);
    }
}