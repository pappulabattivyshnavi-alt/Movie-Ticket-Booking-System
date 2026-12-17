
import java.util.Scanner;

public class MovieTicketBooking {

    static String movieName;
    static int tickets;
    static double totalAmount;
    static boolean booked = false;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== MOVIE TICKET BOOKING =====");
            System.out.println("1. View Movies");
            System.out.println("2. Book Tickets");
            System.out.println("3. View Booking");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Movies:");
                    System.out.println("1. Pushpa 2");
                    System.out.println("2. Devara");
                    System.out.println("3. Kalki");
                    break;

                case 2:
                    if (!booked) {

                        System.out.println("Select Movie:");
                        System.out.println("1. Pushpa 2");
                        System.out.println("2. Devara");
                        System.out.println("3. Kalki");

                        int movieChoice = sc.nextInt();

                        switch (movieChoice) {
                            case 1:
                                movieName = "Pushpa 2";
                                break;
                            case 2:
                                movieName = "Devara";
                                break;
                            case 3:
                                movieName = "Kalki";
                                break;
                            default:
                                System.out.println("Invalid Movie!");
                                movieName = null;
                        }

                        if (movieName != null) {
                            System.out.print("Enter Number of Tickets: ");
                            tickets = sc.nextInt();

                            if (tickets > 0 && tickets <= 10) {
                                totalAmount = tickets * 150;
                                booked = true;

                                System.out.println("Booking Successful!");
                                System.out.println("Total Amount: Rs. " + totalAmount);
                            } else {
                                System.out.println("Enter tickets between 1 and 10.");
                            }
                        }

                    } else {
                        System.out.println("Booking Already Exists!");
                    }
                    break;

                case 3:
                    if (booked) {
                        System.out.println("\nMovie: " + movieName);
                        System.out.println("Tickets: " + tickets);
                        System.out.println("Total Amount: Rs. " + totalAmount);
                    } else {
                        System.out.println("No Booking Found!");
                    }
                    break;

                case 4:
                    if (booked) {
                        booked = false;
                        System.out.println("Booking Cancelled Successfully!");
                    } else {
                        System.out.println("No Booking to Cancel!");
                    }
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
