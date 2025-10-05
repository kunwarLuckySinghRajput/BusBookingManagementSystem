package busManagement;

import java.io.*;
import java.util.*;

public class PassengerManager {
    private List<Passenger> passengers = new ArrayList<>();
    private final String passengerFile = "passengers.txt";
    // ❌ REMOVED: private busesmanager busManager = new busesmanager(); // Not needed, using static calls

    public PassengerManager() {
        loadPassengersFromFile();
    }

    // Book Ticket
    public void bookTicket(String name, String source, String dest, int seats, int busNo) {
        Bus selectedBus = null;
        // 🟢 Using static getBusList()
        for (Bus b : busesmanager.getBusList()) { 
            if (b.getBusNo() == busNo) {
                selectedBus = b;
                break;
            }
        }

        if (selectedBus == null) {
            System.out.println("Bus not found!");
            return;
        }
        // ... (Route validation logic) ...
        if (!selectedBus.getSource().equalsIgnoreCase(source) || 
            !selectedBus.getDestination().equalsIgnoreCase(dest)) {
            System.out.println("This bus does not go on that route!");
            return;
        }

        if (selectedBus.bookSeats(seats)) {
            Passenger p = new Passenger(name, source, dest, seats, busNo);
            passengers.add(p);
            savePassengersToFile();
            busesmanager.saveBusesToFile(); // 🟢 STATIC CALL to save seat count
            System.out.println("Booking successful for " + name + "! " + seats + " seat(s) booked.");
        }
    }

    // Cancel Ticket
    public void cancelTicket(String name, int busNo) {
        Iterator<Passenger> it = passengers.iterator();
        boolean removed = false;
        
        while (it.hasNext()) {
            Passenger p = it.next();
            if (p.getName().equalsIgnoreCase(name) && p.getBusNo() == busNo) {
                // Find the bus and return the seats
                // 🟢 Using static getBusList()
                for (Bus b : busesmanager.getBusList()) { 
                    if (b.getBusNo() == busNo) {
                        b.addAvailableSeats(p.getSeatsBooked());
                        busesmanager.saveBusesToFile(); // 🟢 STATIC CALL to save seat count
                        break;
                    }
                }
                it.remove();
                removed = true;
                break;
            }
        }

        if (removed) {
            savePassengersToFile();
            System.out.println("Ticket cancelled successfully for passenger: " + name);
        } else {
            System.out.println("Booking not found for passenger: " + name);
        }
    }

    // View bookings by name
    public void viewBookingsByName(String name) {
        boolean found = false;
        System.out.println("\n--- Bookings for " + name + " ---");
        for (Passenger p : passengers) {
            if (p.getName().equalsIgnoreCase(name)) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No bookings found for: " + name);
        }
    }

    // View all passengers (for Manager Panel)
    public void viewAllPassengers() {
        if (passengers.isEmpty()) {
            System.out.println("\n🚫 No passengers have booked tickets yet.");
            return;
        }
        System.out.println("\n--- All Passenger Bookings ---");
        for (Passenger p : passengers) {
            System.out.println(p);
        }
    }

    // Load / Save passenger data
    private void savePassengersToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(passengerFile))) {
            for (Passenger p : passengers) {
                bw.write(p.getName() + "," + p.getSource() + "," + p.getDestination() + "," + 
                         p.getSeatsBooked() + "," + p.getBusNo());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving passenger data: " + e.getMessage());
        }
    }

    private void loadPassengersFromFile() {
        File file = new File(passengerFile);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    String name = parts[0];
                    String src = parts[1];
                    String dest = parts[2];
                    int seats = Integer.parseInt(parts[3]);
                    int busNo = Integer.parseInt(parts[4]);
                    passengers.add(new Passenger(name, src, dest, seats, busNo));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading passenger data: " + e.getMessage());
        }
    }
}