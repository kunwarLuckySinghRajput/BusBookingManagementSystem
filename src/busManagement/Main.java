package busManagement;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    /**
     * The Bus Manager panel logic. Accepts the shared Scanner object.
     */
    public static void menu(Scanner sc) { 
        // No local busesmanager instance needed; using static calls.
        PassengerManager pm = new PassengerManager(); 
        
        System.out.println("\n\n======== Bus Manager Panel ========");

        boolean running = true;
        while (running) {
            System.out.println("\n--- Manager Options ---");
            System.out.println("1 : Add Bus");
            System.out.println("2 : Cancel Bus");
            System.out.println("3 : View All Buses");
            System.out.println("4 : View Buses on Particular Route");
            System.out.println("5 : View All Passenger Bookings"); 
            System.out.println("6 : Return to Main Menu"); 
            System.out.print("Enter your choice : ");

            try {
                int choice = sc.nextInt();
                sc.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        System.out.print("Enter bus no. : ");
                        int busnum = sc.nextInt();
                        sc.nextLine(); 
                        
                        System.out.print("Enter bus source : ");
                        String s  = sc.nextLine();
                        System.out.print("Enter bus destination : ");
                        String d = sc.nextLine();
                        System.out.print("Enter total number of seats : ");
                        int Nseats = sc.nextInt();
                        sc.nextLine(); 
                        
                        Bus b1 = new Bus(busnum , s, d ,Nseats);
                        busesmanager.addBus(b1); // STATIC CALL
                        break;
                        
                    case 2 :
                        System.out.print("Enter a bus number to cancel : ");
                        int cancelNum = sc.nextInt();
                        sc.nextLine();
                        busesmanager.cancelBus(cancelNum); // STATIC CALL
                        break;
                        
                    case 3:
                        busesmanager.viewAllBuses(); // STATIC CALL
                        break;
                        
                    case 4 :
                        System.out.print("Enter source : ");
                        String src = sc.nextLine(); 
                        System.out.print("Enter destination : ");
                        String des = sc.nextLine();
                        busesmanager.viewBusesOnroutes(src, des); // STATIC CALL
                        break;
                    
                    case 5:
                        pm.viewAllPassengers();
                        break;
                        
                    case 6:
                        running = false;
                        System.out.println("Returning to Main Menu...");
                        break;
                        
                    default:
                        System.out.println("--- Invalid operation ---");
                }
            } catch (InputMismatchException e) {
                System.out.println("❌ Invalid input. Please enter a number for your choice or data fields.");
                sc.nextLine(); 
            }
        }
    }

    public static void main(String[] args) {
        
        try (Scanner sc = new Scanner(System.in)) {
            int mainChoice = 0;
            
            System.out.println("----------------------------------------------");
            System.out.println("      🚌 Bus Management System is LIVE 🚌      ");
            System.out.println("----------------------------------------------");
            
            while (mainChoice != 3) {
                System.out.println("\n--- Select Panel ---");
                System.out.println("1 : Bus Manager Panel (Add/Cancel Buses)");
                System.out.println("2 : User Booking Panel (Book/Cancel Tickets)");
                System.out.println("3 : Exit System");
                System.out.print("Enter your choice (1, 2, or 3) : ");

                try {
                    if (sc.hasNextInt()) {
                        mainChoice = sc.nextInt();
                        sc.nextLine(); // Consume newline

                        switch (mainChoice) {
                            case 1:
                                menu(sc); 
                                break;
                            case 2:
                                new UserPanel().startUserPanel(sc); 
                                break;
                            case 3:
                                System.out.println("**********************************");
                                System.out.println("********* Thank You ************");
                                System.out.println("**********************************");
                                break;
                            default:
                                System.out.println("--- Invalid choice. Please select 1, 2, or 3. ---");
                        }
                    } else {
                        System.out.println("❌ Invalid input. Please enter a number.");
                        sc.next(); 
                    }
                } catch (InputMismatchException e) {
                    System.out.println("❌ Invalid input. Please enter a number.");
                    sc.nextLine(); 
                }
            }
        } 
    }
}