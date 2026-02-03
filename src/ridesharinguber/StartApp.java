package ridesharinguber;

// --- 0. Singleton.StartApp Execution ---
public class StartApp {
    public static void main(String[] args) {
        // Initialize Managers
        RiderMgr riderMgr = RiderMgr.getRiderMgr();
        DriverMgr driverMgr = DriverMgr.getDriverMgr();
        TripMgr tripMgr = TripMgr.getTripMgr();

        // Adding Users
        Rider keerti = new Rider("Keerti", Rating.FIVE_STARS);
        Rider gaurav = new Rider("Gaurav", Rating.FIVE_STARS);
        riderMgr.addRider("keerti", keerti);
        riderMgr.addRider("gaurav", gaurav);

        Driver yogita = new Driver("Yogita", Rating.THREE_STARS);
        Driver riddhi = new Driver("Riddhi", Rating.FOUR_STARS);
        driverMgr.addDriver("yogita", yogita);
        driverMgr.addDriver("riddhi", riddhi);

        // Creating Trips
        System.out.println("Keerti is requesting a ride...");
        tripMgr.createTrip(keerti, new Location(10, 10), new Location(30, 30));

        System.out.println("\nGaurav is requesting a ride...");
        tripMgr.createTrip(gaurav, new Location(200, 200), new Location(500, 500));
    }
}