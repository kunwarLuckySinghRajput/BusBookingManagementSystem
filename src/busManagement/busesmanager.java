package busManagement;

import java.io.*;
import java.util.*;

public class busesmanager {
    // FIX 1: Make buslist static for application-wide data consistency
    private static List<Bus> buslist = new ArrayList<>();
    private final static String filename = "buses.txt";

    // FIX 2: Use a static initializer block to load data exactly once.
    static {
        loadBusesFromFile();
    }

    // Constructor is empty as loading is handled by the static block.
    public busesmanager() {}

    // FIX 3: All operational methods are static.
    public static void addBus(Bus b) { 
        buslist.add(b);
        System.out.println("Bus added successfully...");
        saveBusesToFile();
    }

    public static void cancelBus(int busnumber) { 
        Iterator<Bus> it = buslist.iterator();
        boolean removed = false;
        while (it.hasNext()) {
            Bus b = it.next();
            if (b.getBusNo() == busnumber) {
                it.remove();
                removed = true;
                break;
            }
        }
        if (removed) {
            System.out.println("Bus removed successfully...");
            saveBusesToFile();
        } else {
            System.out.println("Bus not found!");
        }
    }

    public static void viewAllBuses() { 
        if (buslist.isEmpty()) {
            System.out.println("No buses are currently registered.");
            return;
        }
        System.out.println("\n--- All Available Buses ---");
        for (Bus b : buslist) {
            System.out.println(b);
        }
    }

    public static void viewBusesOnroutes(String s, String d) { 
        boolean found = false;
        System.out.println("\n--- Buses on Route: " + s + " -> " + d + " ---");
        for (Bus b : buslist) {
            if (b.getDestination().equalsIgnoreCase(d) && b.getSource().equalsIgnoreCase(s)) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No buses found for this route.");
        }
    }

    public static void saveBusesToFile() { 
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (Bus b : buslist) {
                bw.write(b.getBusNo() + "," + b.getSource() + "," + b.getDestination() + "," +
                         b.getNoOfSeats() + "," + b.getAvlSeats());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving buses: " + e.getMessage());
        }
    }

    private static void loadBusesFromFile() { 
        File file = new File(filename);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    int busNo = Integer.parseInt(parts[0]);
                    String source = parts[1];
                    String dest = parts[2];
                    int seats = Integer.parseInt(parts[3]);
                    int avlSeats = Integer.parseInt(parts[4]);
                    buslist.add(new Bus(busNo, source, dest, seats, avlSeats)); 
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading buses: " + e.getMessage());
        }
    }

    public static List<Bus> getBusList() { 
        return buslist;
    }
}