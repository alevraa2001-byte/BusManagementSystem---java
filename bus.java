import java.util.*;

class Bus {
    int busId;
    String route;
    int totalSeats;
    int availableSeats;

    Bus(int busId, String route, int totalSeats) {
        this.busId = busId;
        this.route = route;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
    }

    void display() {
        System.out.println("Bus ID: " + busId +
                " | Route: " + route +
                " | Total Seats: " + totalSeats +
                " | Available Seats: " + availableSeats);
    }
}

public class BusManagementSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Bus> buses = new ArrayList<>();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== BUS MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Bus");
            System.out.println("2. View Buses");
            System.out.println("3. Book Seat");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addBus();
                    break;
                case 2:
                    viewBuses();
                    break;
                case 3:
                    bookSeat();
                    break;
                case 4:
                    System.out.println("Thank you! Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void addBus() {
        System.out.print("Enter Bus ID: ");
        int id = sc.nextInt();

        sc.nextLine(); // clear buffer
        System.out.print("Enter Route: ");
        String route = sc.nextLine();

        System.out.print("Enter Total Seats: ");
        int seats = sc.nextInt();

        buses.add(new Bus(id, route, seats));
        System.out.println("Bus added successfully!");
    }

    static void viewBuses() {
        if (buses.isEmpty()) {
            System.out.println("No buses available.");
            return;
        }

        System.out.println("\n--- Bus List ---");
        for (Bus bus : buses) {
            bus.display();
        }
    }

    static void bookSeat() {
        System.out.print("Enter Bus ID: ");
        int id = sc.nextInt();

        for (Bus bus : buses) {
            if (bus.busId == id) {
                if (bus.availableSeats > 0) {
                    bus.availableSeats--;
                    System.out.println("Seat booked successfully!");
                } else {
                    System.out.println("No seats available!");
                }
                return;
            }
        }
        System.out.println("Bus not found!");
    }
}
