import java.util.Scanner;

public class TicketBookingSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TicketService service = new TicketService();

        while (true) {
            System.out.println("\n===== Ticket Booking System =====");
            System.out.println("1. View Available Tickets");
            System.out.println("2. Book Tickets");
            System.out.println("3. Cancel Tickets");
            System.out.println("4. View Booking Details");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    service.viewAvailableTickets();
                    break;

                case 2:
                    System.out.print("Enter tickets to book: ");
                    service.bookTickets(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter tickets to cancel: ");
                    service.cancelTickets(sc.nextInt());
                    break;

                case 4:
                    service.viewBookingDetails();
                    break;

                case 5:
                    System.out.println("Thank you for using the system!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
