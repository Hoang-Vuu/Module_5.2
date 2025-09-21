class TicketReservation {
    private int availableSeats;

    public TicketReservation(int seats) {
        this.availableSeats = seats;
    }

    // Synchronized method to ensure thread safety
    public synchronized boolean reserveTickets(String customerName, int tickets) {
        if (tickets <= availableSeats) {
            availableSeats -= tickets;
            System.out.println(customerName + " reserved " + tickets + " tickets.");
            return true;
        } else {
            System.out.println(customerName + " couldn't reserve " + tickets + " tickets.");
            return false;
        }
    }
}

class Customer extends Thread {
    private TicketReservation reservation;
    private int tickets;

    public Customer(TicketReservation reservation, String name, int tickets) {
        super(name);
        this.reservation = reservation;
        this.tickets = tickets;
    }

    @Override
    public void run() {
        reservation.reserveTickets(getName(), tickets);
    }
}

public class TheaterReservationSystem {
    public static void main(String[] args) {
        // Theater with 10 seats available
        TicketReservation reservation = new TicketReservation(10);

        // Customers requesting tickets
        int[] ticketRequests = {2, 1, 2, 3, 1, 2, 1, 3, 1, 3, 2, 4, 1, 4, 3};

        for (int i = 0; i < ticketRequests.length; i++) {
            Customer customer = new Customer(reservation, "Customer " + (i + 1), ticketRequests[i]);
            customer.start();
        }
    }
}
