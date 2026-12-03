import java.util.Scanner;

class MovieTicket {
    String movieName;
    double ticketPrice;

    // Default Constructor
    MovieTicket() {
        movieName = "Unknown";
        ticketPrice = 0.0;
    }

    // One-Parameter Constructor
    MovieTicket(String movieName) {
        this.movieName = movieName;
        ticketPrice = 0.0;
    }

    // Two-Parameter Constructor
    MovieTicket(String movieName, double ticketPrice) {
        this.movieName = movieName;
        this.ticketPrice = ticketPrice;
    }

    // Copy Constructor
    MovieTicket(MovieTicket t) {
        movieName = t.movieName;
        ticketPrice = t.ticketPrice;
    }

    // Display Method
    void display() {
        System.out.println("Movie Name : " + movieName);
        System.out.println("Ticket Price: Rs. " + ticketPrice);
        System.out.println();
    }
}

public class MovieTicketDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Default Constructor
        MovieTicket t1 = new MovieTicket();

        // One-Parameter Constructor
        System.out.print("Enter Movie Name: ");
        String name = sc.nextLine();
        MovieTicket t2 = new MovieTicket(name);

        // Two-Parameter Constructor
        System.out.print("Enter Movie Name: ");
        String movie = sc.nextLine();
        System.out.print("Enter Ticket Price: ");
        double price = sc.nextDouble();
        MovieTicket t3 = new MovieTicket(movie, price);

        // Copy Constructor
        MovieTicket t4 = new MovieTicket(t3);

        // Display Details
        System.out.println("\n===== Movie Ticket Details =====");
        System.out.println("Ticket 1 (Default Constructor)");
        t1.display();

        System.out.println("Ticket 2 (One-Parameter Constructor)");
        t2.display();

        System.out.println("Ticket 3 (Two-Parameter Constructor)");
        t3.display();

        System.out.println("Ticket 4 (Copy Constructor)");
        t4.display();

        sc.close();
    }
}
