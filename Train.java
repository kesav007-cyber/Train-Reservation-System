public class Train {
    private int trainNo;
    private String name;
    private String source;
    private String destination;
    private double ticketPrice;

    public Train(int trainNo, String name, String source, String destination, double ticketPrice) {
        this.trainNo = trainNo;
        this.name = name;
        this.source = source;
        this.destination = destination;
        this.ticketPrice = ticketPrice;
    }

    public int getTrainNo() { return trainNo; }
    public String getName() { return name; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public double getTicketPrice() { return ticketPrice; }
}
