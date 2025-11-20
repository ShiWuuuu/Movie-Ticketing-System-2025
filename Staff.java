public class Staff extends User {
    private String employeeID;
    private String department;

    public Staff(String userID, String name, String email, String password, String employeeID, String department) {
        super(userID, name, email, password);
        this.employeeID = employeeID;
        this.department = department;
    }

    // Getters and Setters
    public String getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(String employeeID) {
        this.employeeID = employeeID;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    // Staff operations
    public Movie addMovie(int movieID, String title, String genre, int duration) {
        Movie movie = new Movie(movieID, title, genre, duration);
        return movie;
    }

    public Showtime addShowtime(int showtimeID, Movie movie, String date, String time, Hall hall) {
        Showtime showtime = new Showtime(showtimeID, movie, date, time, hall);
        return showtime;
    }

    public TicketBooking createBookingForCustomer(Customer customer, Showtime showtime, String seatNumber) {
        if (customer == null || showtime == null || seatNumber == null) {
            return null;
        }
        
        try {
            TicketBooking booking = new TicketBooking(customer, showtime, seatNumber);
            return booking;
        } catch (Exception e) {
            System.out.println("Error creating booking: " + e.getMessage());
            return null;
        }
    }

    public boolean cancelBooking(TicketBooking booking) {
        if (booking == null) {
            return false;
        }
        
        return booking.cancelBooking();
    }

    @Override
    public String toString() {
        return String.format("%s\nEmployee ID: %s\nDepartment: %s",
                super.toString(),
                employeeID,
                department);
    }
}