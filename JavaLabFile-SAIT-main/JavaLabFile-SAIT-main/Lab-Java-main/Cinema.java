import java.util.Scanner;

class MovieTicket {
    int seatPrice = 200;
    int availableSeats = 50;

    void bookTicket(int seats) {
        if (seats <= availableSeats) {
            int total = seats * seatPrice;
            availableSeats -= seats;

            System.out.println("Booking Successful");
            System.out.println("Total Amount = " + total);
            System.out.println("Remaining Seats = " + availableSeats);
        } else {
            System.out.println("Seats not available");
        }
    }
}

public class MovieTicketDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        MovieTicket mt = new MovieTicket();

        System.out.print("Enter number of seats to book: ");
        int seats = sc.nextInt();

        mt.bookTicket(seats);

        sc.close();
    }
}