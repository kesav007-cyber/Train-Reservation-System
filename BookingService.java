import java.sql.*;
import java.util.ArrayList;

public class BookingService {
    private ArrayList<Train> trains = new ArrayList<>();

    public BookingService() {
        loadTrainsFromDB();
    }

    private void loadTrainsFromDB() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM trains");

            while (rs.next()) {
                trains.add(new Train(
                    rs.getInt("train_no"),
                    rs.getString("name"),
                    rs.getString("source"),
                    rs.getString("destination"),
                    rs.getDouble("ticket_price")
                ));
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void displayTrains() {
        System.out.println("\nAvailable Trains:");
        for (Train t : trains) {
            System.out.println(t.getTrainNo() + " - " + t.getName() + " (" +
                    t.getSource() + " to " + t.getDestination() + ") Fare: ₹" + t.getTicketPrice());
        }
    }

    // Polymorphism - Method Overloading
    public void bookTicket(String passengerName, int trainNo) {
        Passenger p = new Passenger(passengerName, 18);
        Train selectedTrain = findTrain(trainNo);
        if(selectedTrain != null) {
            bookTicket(p, selectedTrain, 1);
        } else {
            System.out.println("Invalid Train Number!");
        }
    }

    public void bookTicket(Passenger passenger, Train train, int seats) {
        double totalFare = seats * train.getTicketPrice();

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO booking(passenger_name, train_no, seats, total_fare) VALUES(?, ?, ?, ?)"
            );
            ps.setString(1, passenger.getName());
            ps.setInt(2, train.getTrainNo());
            ps.setInt(3, seats);
            ps.setDouble(4, totalFare);
            ps.executeUpdate();

            System.out.println("\nBooking Successful!");
            System.out.println("Passenger: " + passenger.getName());
            System.out.println("Train: " + train.getName());
            System.out.println("Seats: " + seats);
            System.out.println("Total Fare: ₹" + totalFare);

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private Train findTrain(int trainNo) {
        for(Train t : trains) {
            if(t.getTrainNo() == trainNo) return t;
        }
        return null;
    }
}
