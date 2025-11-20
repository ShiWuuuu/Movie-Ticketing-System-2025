import java.util.ArrayList;
import java.util.List;

public class Customer extends User {
    private int loyaltyPoints;
    private List<TicketBooking> bookingHistory;
    private double totalSpending;

    public Customer(String userID, String name, String email, String password) {
        super(userID, name, email, password);
        this.loyaltyPoints = 0;
        this.bookingHistory = new ArrayList<>();
        this.totalSpending = 0.0;
    }

    // Getters
    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public List<TicketBooking> getBookingHistory() {
        return new ArrayList<>(bookingHistory); // Return copy for encapsulation
    }

    public double getTotalSpending() {
        return totalSpending;
    }

    // Customer operations
    public void addPoints(int points) {
        if (points > 0) {
            loyaltyPoints += points;
        }
    }

    public boolean redeemPoints(int points) {
        if (points <= 0) return false;
        if (loyaltyPoints >= points) {
            loyaltyPoints -= points;
            return true;
        }
        return false;
    }

    public TicketBooking purchaseTicket(Showtime showtime, String seatNumber) {
        if (seatNumber == null || showtime == null) {
            throw new IllegalArgumentException("Showtime and seat number cannot be null");
        }

        if (!showtime.checkSeatAvailability()) {
            System.out.println("No available seats for this showtime");
            return null;
        }

        try {
            TicketBooking booking = new TicketBooking(this, showtime, seatNumber);
            bookingHistory.add(booking);
            totalSpending += booking.getPrice();
            
            return booking;
        } catch (Exception e) {
            System.out.println("Error processing booking: " + e.getMessage());
            return null;
        }
    }

    public boolean cancelBooking(TicketBooking booking) {
        if (booking == null || !bookingHistory.contains(booking)) {
            return false;
        }

        if (booking.cancelBooking()) {
            totalSpending -= booking.getPrice();
            return true;
        }
        return false;
    }

    public void printBookingHistory() {
        if (bookingHistory.isEmpty()) {
            System.out.println("No booking history found");
            return;
        }

        System.out.println("\n----- Booking History -----");
        System.out.printf("%-5s %-20s %-12s %-8s %-6s %-8s %-10s\n",
                "ID", "Movie", "Date", "Time", "Seat", "Price", "Status");
        
        for (TicketBooking booking : bookingHistory) {
            System.out.printf("%-5d %-20s %-12s %-8s %-6s RM%-7.2f %-10s\n",
                    booking.getBookingID(),
                    booking.getShowtime().getMovie().getTitle(),
                    booking.getShowtime().getDate(),
                    booking.getShowtime().getTime(),
                    booking.getSeatNumber(),  // Changed from booking.getSeat().getSeatNumber()
                    booking.getPrice(),
                    booking.getStatus());
        }
    }

    @Override
    public String toString() {
        return String.format("%s\nLoyalty Points: %d\nTotal Spending: RM%.2f\nBookings: %d",
                super.toString(),
                loyaltyPoints,
                totalSpending,
                bookingHistory.size());
    }
}