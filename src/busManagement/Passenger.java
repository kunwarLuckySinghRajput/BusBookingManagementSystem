package busManagement;

public class Passenger {
    private String name;
    private String source;
    private String destination;
    private int seatsBooked;
    private int busNo;

    public Passenger(String name, String source, String destination, int seatsBooked, int busNo) {
        this.name = name;
        this.source = source;
        this.destination = destination;
        this.seatsBooked = seatsBooked;
        this.busNo = busNo;
    }

    // getters
    public String getName() { return name; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public int getSeatsBooked() { return seatsBooked; }
    public int getBusNo() { return busNo; }

    @Override
    public String toString() {
        return "Passenger [name=" + name + ", busNo=" + busNo + ", route=" + source + "->" + destination +
               ", seats=" + seatsBooked + "]";
    }
}