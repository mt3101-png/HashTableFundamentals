import java.util.*;

class ParkingSpot {

    String licensePlate;
    long entryTime;
    boolean occupied;

    ParkingSpot() {
        licensePlate = null;
        occupied = false;
    }
}

public class ParkingLotOpenAddressing {

    private static final int SIZE = 500;

    private ParkingSpot[] table = new ParkingSpot[SIZE];

    private int totalProbes = 0;
    private int vehiclesParked = 0;

    public ParkingLotOpenAddressing() {

        for (int i = 0; i < SIZE; i++) {
            table[i] = new ParkingSpot();
        }
    }

    // Hash function
    private int hash(String licensePlate) {

        int hash = 0;

        for (char c : licensePlate.toCharArray()) {
            hash = (hash * 31 + c) % SIZE;
        }

        return hash;
    }

    // Park vehicle using linear probing
    public void parkVehicle(String licensePlate) {

        int index = hash(licensePlate);

        int probes = 0;

        while (table[index].occupied) {

            index = (index + 1) % SIZE;
            probes++;
        }

        table[index].licensePlate = licensePlate;
        table[index].entryTime = System.currentTimeMillis();
        table[index].occupied = true;

        totalProbes += probes;
        vehiclesParked++;

        System.out.println("parkVehicle(\"" + licensePlate + "\") → Assigned spot #" +
                index + " (" + probes + " probes)");
    }

    // Exit vehicle
    public void exitVehicle(String licensePlate) {

        int index = hash(licensePlate);

        int probes = 0;

        while (table[index].occupied) {

            if (licensePlate.equals(table[index].licensePlate)) {

                long exitTime = System.currentTimeMillis();

                long duration = exitTime - table[index].entryTime;

                double hours = duration / 3600000.0;

                double fee = hours * 5;

                table[index].occupied = false;
                table[index].licensePlate = null;

                System.out.printf("exitVehicle(\"%s\") → Spot #%d freed, Duration: %.2f h, Fee: $%.2f\n",
                        licensePlate, index, hours, fee);

                return;
            }

            index = (index + 1) % SIZE;
            probes++;

            if (probes > SIZE) break;
        }

        System.out.println("Vehicle not found");
    }

    // Find nearest available spot
    public void findNearestSpot() {

        for (int i = 0; i < SIZE; i++) {

            if (!table[i].occupied) {

                System.out.println("Nearest available spot: #" + i);
                return;
            }
        }

        System.out.println("Parking lot full");
    }

    // Statistics
    public void getStatistics() {

        int occupied = 0;

        for (ParkingSpot spot : table) {

            if (spot.occupied) occupied++;
        }

        double occupancy = (occupied * 100.0) / SIZE;

        double avgProbes = vehiclesParked == 0 ? 0 :
                (double) totalProbes / vehiclesParked;

        System.out.println("\nParking Statistics");
        System.out.println("Occupancy: " + occupancy + "%");
        System.out.println("Average Probes: " + avgProbes);
    }

    public static void main(String[] args) {

        ParkingLotOpenAddressing lot =
                new ParkingLotOpenAddressing();

        lot.parkVehicle("ABC-1234");
        lot.parkVehicle("ABC-1235");
        lot.parkVehicle("XYZ-9999");

        lot.findNearestSpot();

        lot.exitVehicle("ABC-1234");

        lot.getStatistics();
    }
}