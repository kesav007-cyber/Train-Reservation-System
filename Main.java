import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BookingService service = new BookingService();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Train Reservation System =====");
            System.out.println("1. View Trains");
            System.out.println("2. Book Ticket");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    service.displayTrains();
                    break;
                case 2:
                    System.out.print("Enter Passenger Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();
                    System.out.print("Enter Train No: ");
                    int trainNo = sc.nextInt();
                    service.bookTicket(name, trainNo);
                    break;
                case 3:
                    System.out.println("Thank you for using the system!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 3);
        sc.close();
    }
}
