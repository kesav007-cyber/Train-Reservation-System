public abstract class Booking {
    protected Passenger passenger;
    protected Train train;
    protected int seats;

    public Booking(Passenger passenger, Train train, int seats) {
        this.passenger = passenger;
        this.train = train;
        this.seats = seats;
    }

    public abstract double calculateFare(); // Abstract Method
}
