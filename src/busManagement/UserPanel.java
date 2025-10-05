package busManagement;

import java.util.InputMismatchException;
import java.util.Scanner;

public class UserPanel {
    private PassengerManager passengerManager = new PassengerManager();
    // No busesmanager or Scanner instances needed here.

    /**
     * Starts the User Panel interface. Accepts the shared Scanner object.
     */
    public void startUserPanel(Scanner sc) { 
        boolean running = true;
        System.out.println("\n\n========== Welcome to User Panel ==========");

        while (running) {
            System.out.println("\n--- User Options ---");
            System.out.println("1 : View All Buses (Routes)");         
            System.out.println("2 : View Available Buses for a Route"); 
            System.out.println("3 : Book Ticket");                    
            System.out.println("4 : Cancel Ticket");                  
            System.out.println("5 : View My Bookings");               
            System.out.println("6 : Exit");                           
            System.out.print("Enter choice: ");
            
            try {
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        busesmanager.viewAllBuses(); // STATIC CALL
                        break;
                        
                    case 2:
                        System.out.print("Enter source: ");
                        String src = sc.nextLine();
                        System.out.print("Enter destination: ");
                        String dest = sc.nextLine();
                        busesmanager.viewBusesOnroutes(src, dest); // STATIC CALL
                        break;

                    case 3:
                        System.out.print("Enter your name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter source: ");
                        String s = sc.nextLine();
                        System.out.print("Enter destination: ");
                        String d = sc.nextLine();
                        System.out.print("Enter number of seats: ");
                        int seats = sc.nextInt();
                        System.out.print("Enter bus number: ");
                        int busNo = sc.nextInt();
                        sc.nextLine();
                        passengerManager.bookTicket(name, s, d, seats, busNo);
                        break;

                    case 4:
                        System.out.print("Enter your name: ");
                        String pname = sc.nextLine();
                        System.out.print("Enter bus number: ");
                        int pbno = sc.nextInt();
                        sc.nextLine();
                        passengerManager.cancelTicket(pname, pbno);
                        break;

                    case 5:
                        System.out.print("Enter your name: ");
                        String n = sc.nextLine();
                        passengerManager.viewBookingsByName(n);
                        break;

                    case 6:
                        running = false;
                        System.out.println("Returning to Main Menu...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (InputMismatchException e) {
                System.out.println("❌ Invalid input. Please enter a number for your choice or data fields.");
                sc.nextLine(); 
            }
        }
    }
}