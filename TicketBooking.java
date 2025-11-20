public class TicketBooking {
    private static int nextBookingID = 1;
    
    private int bookingID;
    private Customer customer;
    private Showtime showtime;
    private String seatNumber; // Store seat number instead of seat object
    private String status;
    private double price;
    private Payment payment;

    public TicketBooking(Customer customer, Showtime showtime, String seatNumber) {
        this.bookingID = nextBookingID++;
        this.customer = customer;
        this.showtime = showtime;
        this.seatNumber = seatNumber;
        this.status = "Pending";
        
        // Reserve the seat in the showtime
        if (!showtime.reserveSeat(seatNumber)) {
            throw new IllegalArgumentException("Seat " + seatNumber + " is not available");
        }
        
        this.price = calculatePrice();
    }

    // Get the actual seat object when needed (but don't store it)
    public Seat getSeat() {
        return showtime.getSeat(seatNumber);
    }
    
    public String getSeatNumber() {
        return seatNumber;
    }

    // Other methods remain similar but use seatNumber instead of seat object
    public boolean cancelBooking() {
        if (!"Cancelled".equals(status)) {
            status = "Cancelled";
            showtime.releaseSeat(seatNumber);
            if (payment != null) {
                payment.processRefund();
            }
            return true;
        }
        return false;
    }

    public double calculatePrice() {
        // Basic price calculation logic
        double basePrice = 10.0; // Base price
        
        // Add premium for certain seats or showtime(s)
        Seat seat = getSeat();
        if (seat != null && (seat.getRow().equals("A") || seat.getRow().equals("B"))) {
            basePrice += 5.0;
        }
        return basePrice;
    }

    // Getters and setters
    public int getBookingID() {
        return bookingID;
    }

    public void setBookingID(int id) {
        this.bookingID = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Showtime getShowtime() {
        return showtime;
    }

    public void setShowtime(Showtime showtime) {
        this.showtime = showtime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean confirmBooking(Payment payment) {
        if ("Pending".equals(status)) {
            this.payment = payment;
            if (payment.processPayment()) {
                status = "Confirmed";
                return true;
            }
        }
        return false;
    }
}
