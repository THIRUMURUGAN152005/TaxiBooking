import java.util.*;

public class TaxiBooking {
    static List<Taxi> taxis = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static int custmercount = 1; // kept your original variable name

    public static void main(String[] args) {

        System.out.print("Enter number of taxis: ");
        int numtaxis = sc.nextInt();
        initializeTaxis(numtaxis);

        while (true) {
            System.out.println("\n1. BOOK TAXI\n2. DISPLAY TAXI DETAILS\n3. EXIT");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    bookTaxi();
                    break;

                case 2:
                    displayTaxiDetails();
                    break;
                case 3:
                    System.out.println("Exiting");
                    return;
                default:
                    System.out.println("Invalid choice. Try again");
            }

        }
    }

    public static void initializeTaxis(int n) {
        for (int i = 1; i <= n; i++) {
            taxis.add(new Taxi(i));
        }
    }

    public static void bookTaxi() {
        int customerid = custmercount++;
        System.out.print("Enter pickup point (A-F): ");
        char pickup = sc.next().toUpperCase().charAt(0);
        System.out.print("Enter drop point (A-F): ");
        char drop = sc.next().toUpperCase().charAt(0);
        System.out.print("Enter pickup time (in hours): ");
        int pickuptime = sc.nextInt();

        Taxi selectedTaxi = null;
        int minDistance = Integer.MAX_VALUE; // corrected from MIN_VALUE
        for (Taxi taxi : taxis) {

            if (taxi.isAvailable(pickuptime)) {
                int distance = Math.abs(taxi.currentPoint - pickup);

                if (distance < minDistance
                        || (distance == minDistance && (selectedTaxi == null || taxi.totalEarnings < selectedTaxi.totalEarnings))) {
                    selectedTaxi = taxi;
                    minDistance = distance;
                }
            }
        }
        if (selectedTaxi == null) {
            System.out.println("Booking rejected. No taxi available.");
            return;
        }
        int droptime = pickuptime + Math.abs(drop - pickup);
        int amount = selectedTaxi.calculateEarnings(pickup, drop);
        int bookingid = selectedTaxi.bookings.size() + 1;

        Booking booking = new Booking(bookingid, customerid, pickup, drop, pickuptime, droptime, amount);
        selectedTaxi.addBooking(booking);
        System.out.println("Taxi-" + selectedTaxi.id + " is allocated");
    }

    public static void displayTaxiDetails() {
        for (Taxi taxi : taxis) {
            System.out.println("Taxi-" + taxi.id + " total earnings: RS." + taxi.totalEarnings);
            System.out.printf("%-10s %-10s %-6s %-6s %-12s %-9s %-6s%n",
                    "bookingid", "customerid", "from", "to", "pickuptime", "droptime", "amount");
            for (Booking booking : taxi.bookings) {
                System.out.printf("%-10d %-10d %-6c %-6c %-12d %-9d %-6d%n",
                        booking.bookingid, booking.customerid, booking.from, booking.to, booking.pickuptime, booking.droptime, booking.amount);
            }
            System.out.println(); // blank line between taxis
        }
    }
}
