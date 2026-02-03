package ridesharinguber;

import java.util.*;

// --- 1. Common Definitions (common.hpp) ---
enum Rating {
    UNASSIGNED, ONE_STAR, TWO_STARS, THREE_STARS, FOUR_STARS, FIVE_STARS
}

enum TripStatus {
    UNASSIGNED, DRIVER_ON_THE_WAY, DRIVER_ARRIVED, STARTED, PAUSED, CANCELLED, COMPLETED
}

class Location {
    int latitude;
    int longitude;

    public Location(int latitude, int longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }
}

// --- 2. UberApp.User Models (rider.hpp, driver.hpp) ---
class User {
    protected String name;
    protected Rating rating;

    public User(String name, Rating rating) {
        this.name = name;
        this.rating = rating;
    }

    public String getName() { return name; }
    public Rating getRating() { return rating; }
}

class Rider extends User {
    public Rider(String name, Rating rating) {
        super(name, rating);
    }
}

class Driver extends User {
    public Driver(String name, Rating rating) {
        super(name, rating);
    }
}

// --- 3. Manager Classes (riderMgr.hpp, driverMgr.hpp) ---
class RiderMgr {
    private static RiderMgr riderMgrInstance = null;
    private Map<String, Rider> ridersMap = new HashMap<>();

    private RiderMgr() {}

    public static synchronized RiderMgr getRiderMgr() {
        if (riderMgrInstance == null) riderMgrInstance = new RiderMgr();
        return riderMgrInstance;
    }

    public void addRider(String name, Rider rider) {
        ridersMap.put(name, rider);
    }

    public Rider getRider(String name) {
        return ridersMap.get(name);
    }
}

class DriverMgr {
    private static DriverMgr driverMgrInstance = null;
    private Map<String, Driver> driversMap = new HashMap<>();

    private DriverMgr() {}

    public static synchronized DriverMgr getDriverMgr() {
        if (driverMgrInstance == null) driverMgrInstance = new DriverMgr();
        return driverMgrInstance;
    }

    public void addDriver(String name, Driver driver) {
        driversMap.put(name, driver);
    }

    public Map<String, Driver> getDrivers() {
        return driversMap;
    }
}

// --- 4. Strategy Patterns (pricingStrategy.hpp, driverMatchingStrategy.hpp) ---
class TripMetaData {
    private Location src;
    private Location dst;
    private Rating riderRating;

    public TripMetaData(Location src, Location dst, Rating riderRating) {
        this.src = src;
        this.dst = dst;
        this.riderRating = riderRating;
    }

    public Rating getRiderRating() { return riderRating; }
}

interface PricingStrategy {
    double calculatePrice(TripMetaData metaData);
}

class DefaultPricingStrategy implements PricingStrategy {
    @Override
    public double calculatePrice(TripMetaData metaData) {
        return 100.0;
    }
}

class RatingBasedPricingStrategy implements PricingStrategy {
    @Override
    public double calculatePrice(TripMetaData metaData) {
        return metaData.getRiderRating().ordinal() >= Rating.FOUR_STARS.ordinal() ? 155.0 : 100.0;
    }
}

interface DriverMatchingStrategy {
    Driver matchDriver(TripMetaData metaData);
}

class LeastTimeBasedMatchingStrategy implements DriverMatchingStrategy {
    @Override
    public Driver matchDriver(TripMetaData metaData) {
        System.out.println("Matching driver using UberApp.LeastTimeBasedMatchingStrategy...");
        // In the original repo, this just picks a driver from the map
        Map<String, Driver> drivers = DriverMgr.getDriverMgr().getDrivers();
        if (drivers.isEmpty()) return null;
        return drivers.values().iterator().next();
    }
}

// --- 5. Strategy Manager (strategyMgr.hpp) ---
class StrategyMgr {
    private static StrategyMgr strategyMgrInstance = null;

    private StrategyMgr() {}

    public static synchronized StrategyMgr getStrategyMgr() {
        if (strategyMgrInstance == null) strategyMgrInstance = new StrategyMgr();
        return strategyMgrInstance;
    }

    public PricingStrategy determinePricingStrategy(TripMetaData metaData) {
        // Logic from original repo: Based on metadata, decide strategy
        return new RatingBasedPricingStrategy();
    }

    public DriverMatchingStrategy determineMatchingStrategy(TripMetaData metaData) {
        return new LeastTimeBasedMatchingStrategy();
    }
}

// --- 6. UberApp.Trip Core (trip.hpp, tripMgr.hpp) ---
class Trip {
    private static int nextTripId = 1;
    private int tripId;
    private Rider rider;
    private Driver driver;
    private Location src;
    private Location dst;
    private double price;
    private TripStatus status;
    private PricingStrategy pricingStrategy;
    private DriverMatchingStrategy driverMatchingStrategy;

    public Trip(Rider rider, Driver driver, Location src, Location dst, double price,
                PricingStrategy pricingStrategy, DriverMatchingStrategy driverMatchingStrategy) {
        this.tripId = nextTripId++;
        this.rider = rider;
        this.driver = driver;
        this.src = src;
        this.dst = dst;
        this.price = price;
        this.status = TripStatus.DRIVER_ON_THE_WAY;
        this.pricingStrategy = pricingStrategy;
        this.driverMatchingStrategy = driverMatchingStrategy;
    }

    public void displayTripDetails() {
        System.out.println("\n--- UberApp.Trip Details ---");
        System.out.println("UberApp.Trip ID: " + tripId);
        System.out.println("UberApp.Rider: " + rider.getName());
        System.out.println("UberApp.Driver: " + driver.getName());
        System.out.println("Price: " + price);
        System.out.println("Status: " + status);
    }
}

class TripMgr {
    private static TripMgr tripMgrInstance = null;
    private Map<Integer, Trip> tripsMap = new HashMap<>();

    private TripMgr() {}

    public static synchronized TripMgr getTripMgr() {
        if (tripMgrInstance == null) tripMgrInstance = new TripMgr();
        return tripMgrInstance;
    }

    public void createTrip(Rider rider, Location src, Location dst) {
        TripMetaData metaData = new TripMetaData(src, dst, rider.getRating());

        StrategyMgr strategyMgr = StrategyMgr.getStrategyMgr();
        PricingStrategy pricingStrategy = strategyMgr.determinePricingStrategy(metaData);
        DriverMatchingStrategy matchingStrategy = strategyMgr.determineMatchingStrategy(metaData);

        Driver driver = matchingStrategy.matchDriver(metaData);
        double price = pricingStrategy.calculatePrice(metaData);

        Trip trip = new Trip(rider, driver, src, dst, price, pricingStrategy, matchingStrategy);
        tripsMap.put(trip.hashCode(), trip);
        trip.displayTripDetails();
    }
}