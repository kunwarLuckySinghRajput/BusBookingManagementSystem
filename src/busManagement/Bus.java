package busManagement;

public class Bus {
    private int busNo;
    private String source;
    private String destination;
    private int noOfSeats;
    private int AvlSeats;

    // Constructor when creating a new bus
    public Bus(int busNo, String source, String destination, int noOfSeats) {
        this.busNo = busNo;
        this.source = source;
        this.destination = destination;
        this.noOfSeats = noOfSeats;
        this.AvlSeats = noOfSeats;
    }

    // Constructor used while loading from file (to preserve AvlSeats)
    public Bus(int busNo, String source, String destination, int noOfSeats, int avlSeats) {
        this.busNo = busNo;
        this.source = source;
        this.destination = destination;
        this.noOfSeats = noOfSeats;
        this.AvlSeats = avlSeats;
    }

    public int getBusNo() { return busNo; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public int getNoOfSeats() { return noOfSeats; }
    public int getAvlSeats() { return AvlSeats; }

    // Book seats (decrease available seats)
    public boolean bookSeats(int count) {
        // Added check for count > 0 to prevent booking zero or negative seats
        if (count > 0 && count <= AvlSeats) { 
            AvlSeats -= count;
            return true;
        } else {
            System.out.println("❌ Not enough available seats or invalid seat count!");
            return false;
        }
    }

    // Cancel seats (increase available seats)
    public void addAvailableSeats(int count) {
        AvlSeats += count;
        if (AvlSeats > noOfSeats) {
            AvlSeats = noOfSeats; // can't exceed total seats
        }
    }

    @Override
    public String toString() {
        return "Bus [busNo=" + busNo + ", Route=" + source + " -> " + destination + 
               ", TotalSeats=" + noOfSeats + ", AvlSeats=" + AvlSeats + "]";
    }
}