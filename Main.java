import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<Movie> movies = new ArrayList<>();
    private static List<Hall> halls = new ArrayList<>();
    private static List<Showtime> showtimes = new ArrayList<>();
    private static List<User> users = new ArrayList<>(); // Contains both Staff and Customers
    private static Scanner scanner = new Scanner(System.in);
    private static User currentUser = null;
    private static List<TicketBooking> allBookings = new ArrayList<>(); // Add this with other class

    public static void main(String[] args) {
        // Initialize data
        initializeData();
        
        // Display welcome message
        System.out.println(">> Welcome to the Movie Ticket Booking System! <<");
        
        // Main login loop
        boolean running = true;
        while (running) {
            if (currentUser == null) {
                // Not logged in - show login menu
                System.out.println("\n-----+ [ LOGIN MENU ] +-----");
                System.out.println("| 1. Customer Login");
                System.out.println("| 2. Staff Login");
                System.out.println("| 3. Customer Registration");
                System.out.println("| 0. Exit");
                System.out.print("| Please select an option: ");
                
                int choice = scanner.nextInt();
                scanner.nextLine(); // consume newline
                
                switch (choice) {
                    case 1:
                        currentUser = customerLogin();
                        break;
                    case 2:
                        currentUser = staffLogin();
                        break;
                    case 3:
                        customerRegistration();
                        break;
                    case 0:
                        running = false;
                        System.out.println("| Thank you for using our system. Goodbye!");
                        break;
                    default:
                        System.out.println("| Invalid option. Please try again.");
                }
            } else {
                // User is logged in - show appropriate menu
                if (currentUser instanceof Staff) {
                    staffMenu((Staff) currentUser);
                } else if (currentUser instanceof Customer) {
                    customerMenu((Customer) currentUser);
                }
            }
        }
    }
    
    private static void initializeData() {
        // Create movies
        Movie movie1 = new Movie(1, "Inception", "Sci-Fi", 148);
        movie1.setDirector("Christopher Nolan");
        movie1.setRating("PG-13");
        movie1.addToCast("Leonardo DiCaprio");
        
        Movie movie2 = new Movie(2, "The Shawshank Redemption", "Drama", 142);
        movie2.setDirector("Frank Darabont");
        movie2.setRating("R");
        movie2.addToCast("Tim Robbins");
        
        Movie movie3 = new Movie(3, "The Dark Knight", "Action", 152);
        movie3.setDirector("Christopher Nolan");
        movie3.setRating("PG-13");
        movie3.addToCast("Christian Bale");
        
        movies.add(movie1);
        movies.add(movie2);
        movies.add(movie3);
        
        // Create halls
        Hall hall1 = new Hall(1, 50);
        Hall hall2 = new Hall(2, 100);
        
        // Add seats to halls - Hall 1 (5 rows x 10 columns = 50 seats)
        for (int i = 0; i < 5; i++) {
            for (int j = 1; j <= 10; j++) {
                hall1.addSeat(new Seat("" + (char)('A' + i) + j, "" + (char)('A' + i), j));
            }
        }
        
        // Add seats to halls - Hall 2 (10 rows x 10 columns = 100 seats)
        for (int i = 0; i < 10; i++) {
            for (int j = 1; j <= 10; j++) {
                hall2.addSeat(new Seat("" + (char)('A' + i) + j, "" + (char)('A' + i), j));
            }
        }
        
        halls.add(hall1);
        halls.add(hall2);
        
        // Create showtimes
        showtimes.add(new Showtime(1, movie1, "2023-12-25", "19:30", hall1));
        showtimes.add(new Showtime(2, movie1, "2023-12-25", "22:00", hall2));
        showtimes.add(new Showtime(3, movie2, "2023-12-25", "15:00", hall1));
        showtimes.add(new Showtime(4, movie3, "2023-12-26", "20:00", hall2));
        
        // Create some default users
        Customer customer1 = new Customer("C001", "Alex", "alex", "123");
        Customer customer2 = new Customer("C002", "Jane Smith", "jane@example.com", "456");
        Staff staff1 = new Staff("S001", "Admin User", "test", "123", "EMP001", "Management");
        Staff staff2 = new Staff("S002", "Ticket Staff", "staff@cinema.com", "staff123", "EMP002", "Ticket Sales");
        
        users.add(customer1);
        users.add(customer2);
        users.add(staff1);
        users.add(staff2);
    }
    
    private static Customer customerLogin() {
        System.out.println("\n-----+ [ CUSTOMER LOGIN ] +-----");
        System.out.print("| Email: ");
        String email = scanner.nextLine();
        System.out.print("| Password: ");
        String password = scanner.nextLine();
        
        for (User user : users) {
            if (user instanceof Customer && 
                user.getEmail().equals(email) && 
                user.getPassword().equals(password)) {
                System.out.println("| Login successful! Welcome, " + user.getName() + ".");
                return (Customer) user;
            }
        }
        
        System.out.println("| Invalid email or password. Please try again.");
        return null;
    }
    
    private static Staff staffLogin() {
        System.out.println("\n-----+ [ STAFF LOGIN ] +-----");
        System.out.print("| Email: ");
        String email = scanner.nextLine();
        System.out.print("| Password: ");
        String password = scanner.nextLine();
        
        for (User user : users) {
            if (user instanceof Staff && 
                user.getEmail().equals(email) && 
                user.getPassword().equals(password)) {
                System.out.println("| Login successful! Welcome, " + user.getName() + ".");
                return (Staff) user;
            }
        }
        
        System.out.println("| Invalid email or password. Please try again.");
        return null;
    }
    
    private static void customerRegistration() {
        System.out.println("\n-----+ [ CUSTOMER REGISTRATION ] +-----");
        System.out.print("| Name: ");
        String name = scanner.nextLine();
        System.out.print("| Email: ");
        String email = scanner.nextLine();
        System.out.print("| Password: ");
        String password = scanner.nextLine();
        
        // Check if email already exists
        for (User user : users) {
            if (user.getEmail().equals(email)) {
                System.out.println("| Email already registered. Please login instead.");
                return;
            }
        }
        
        // Create new customer
        String customerID = "C" + (users.stream().filter(u -> u instanceof Customer).count() + 1);
        Customer newCustomer = new Customer(customerID, name, email, password);
        users.add(newCustomer);
        
        System.out.println("| Registration successful! You can now login with your credentials.");
    }
    
    private static void customerMenu(Customer customer) {
        System.out.println("\n-----+ [ CUSTOMER MENU ] +-----");
        System.out.println("| 1. Browse Movies");
        System.out.println("| 2. View My Bookings");
        System.out.println("| 3. View Loyalty Points");
        System.out.println("| 0. Logout");
        System.out.print("| Please select an option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        switch (choice) {
            case 1:
                browseMovies(customer);
                break;
            case 2:
                viewCustomerBookings(customer);
                break;
            case 3:
                System.out.println("\n| Your current loyalty points: " + customer.getLoyaltyPoints());
                break;
            case 0:
                System.out.println("| Logging out... Goodbye, " + customer.getName() + "!");
                currentUser = null;
                break;
            default:
                System.out.println("| Invalid option. Please try again.");
        }
    }
    
    private static void staffMenu(Staff staff) {
        System.out.println("\n-----+ [ STAFF MENU } +-----");
        System.out.println("| 1. Manage Movies");
        System.out.println("| 2. Manage Showtimes");
        System.out.println("| 3. View All Bookings");
        System.out.println("| 0. Logout");
        System.out.print("| Please select an option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        switch (choice) {
            case 1:
                manageMovies(staff);
                break;
            case 2:
                manageShowtimes(staff);
                break;
            case 3:
                viewAllBookings(staff);
                break;
            case 0:
                System.out.println("| Logging out... Goodbye, " + staff.getName() + "!");
                currentUser = null;
                break;
            default:
                System.out.println("| Invalid option. Please try again.");
        }
    }
    
    private static void browseMovies(Customer customer) {
        System.out.println("\n-----+ [ AVAILABLE MOVIES ] +-----");
        for (int i = 0; i < movies.size(); i++) {
            Movie movie = movies.get(i);
            System.out.printf("| %d. %s (%s, %d min)\n", 
                i + 1, 
                movie.getTitle(), 
                movie.getGenre(), 
                movie.getDuration());
        }
        
        System.out.print("\n| Select a movie to see showtimes (0 to go back): ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        if (choice > 0 && choice <= movies.size()) {
            Movie selectedMovie = movies.get(choice - 1);
            showMovieDetails(selectedMovie, customer);
        }
    }
    
    private static void showMovieDetails(Movie movie, Customer customer) {
        System.out.println("\n-----+ [ " + movie.getTitle().toUpperCase() + " ] +-----");
        System.out.println("| Genre: " + movie.getGenre());
        System.out.println("| Duration: " + movie.getDuration() + " minutes");
        System.out.println("| Director: " + movie.getDirector());
        System.out.println("| Rating: " + movie.getRating());
        System.out.println("\n| Cast: " + String.join(", ", movie.getCast()));
        
        // Show available showtimes for this movie
        List<Showtime> movieShowtimes = new ArrayList<>();
        for (Showtime st : showtimes) {
            if (st.getMovie().getMovieID() == movie.getMovieID()) {
                movieShowtimes.add(st);
            }
        }
        
        if (movieShowtimes.isEmpty()) {
            System.out.println("\n| No showtimes available for this movie.");
            return;
        }
        
        System.out.println("\n-----+ [ AVAILABLE SHOWTIMES ] +-----");
        for (int i = 0; i < movieShowtimes.size(); i++) {
            Showtime st = movieShowtimes.get(i);
            System.out.printf("| %d. %s at %s (Hall %d, %d seats available)\n",
                i + 1,
                st.getDate(),
                st.getTime(),
                st.getHall().getHallNumber(),
                st.getAvailableSeats());
        }
        
        System.out.print("\n| Select a showtime to book (0 to go back): ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        if (choice > 0 && choice <= movieShowtimes.size()) {
            Showtime selectedShowtime = movieShowtimes.get(choice - 1);
            bookTicket(selectedShowtime, customer);
        }
    }
    
    private static void bookTicket(Showtime showtime, Customer customer) {
        System.out.println("\n-----+ [ BOOKING FOR " + showtime.getMovie().getTitle().toUpperCase() + " ] +-----");
        System.out.println("| Date: " + showtime.getDate());
        System.out.println("| Time: " + showtime.getTime());
        System.out.println("| Hall: " + showtime.getHall().getHallNumber());
        
        // Show available seats
        Hall hall = showtime.getHall();
        System.out.println("\n-----+ [ AVAILABLE SEATS ] +-----");
        System.out.println("| (Seats marked with 'X' are already booked)");
        System.out.println("\n[             Screen             ]");
        
        // Determine number of rows and columns based on the hall
        int rows, cols;
        if (hall.getHallNumber() == 1) {
            rows = 5; // Hall 1: 5 rows x 10 columns
            cols = 10;
        } else {
            rows = 10; // Hall 2: 10 rows x 10 columns
            cols = 10;
        }
        
        // Display column numbers
        System.out.print("   ");
        for (int c = 1; c <= cols; c++) {
            System.out.printf("%2d ", c);
        }
        System.out.println();
        
        // Get list of booked seats for this showtime
        List<String> bookedSeats = new ArrayList<>();
        for (TicketBooking booking : allBookings) {
            if (booking.getShowtime().getShowtimeID() == showtime.getShowtimeID() && 
                booking.getStatus().equals("Confirmed")) {
                bookedSeats.add(booking.getSeatNumber());
            }
        }
        
        // Display seat map
        for (int r = 0; r < rows; r++) {
            char rowChar = (char)('A' + r);
            System.out.print(rowChar + "  ");
            
            for (int c = 1; c <= cols; c++) {
                String seatNumber = "" + rowChar + c;
                if (bookedSeats.contains(seatNumber)) {
                    System.out.print(" X ");
                } else {
                    System.out.printf("%2s ", seatNumber);
                }
            }
            System.out.println();
        }
        
        // Select seat
        System.out.print("\n| Enter seat number (e.g., A1) or 0 to cancel: ");
        String seatChoice = scanner.nextLine().toUpperCase();
        
        if (!seatChoice.equals("0")) {
            // Check if seat is valid for this hall
            boolean validSeat = false;
            char row = seatChoice.charAt(0);
            int maxRow = (hall.getHallNumber() == 1) ? 'E' : 'J';
            
            if (seatChoice.length() >= 2 && row >= 'A' && row <= maxRow) {
                try {
                    int col = Integer.parseInt(seatChoice.substring(1));
                    if (col >= 1 && col <= cols) {
                        validSeat = true;
                    }
                } catch (NumberFormatException e) {
                    validSeat = false;
                }
            }
            
            if (!validSeat) {
                System.out.println("\n| Invalid seat selection. Please try again.");
                return;
            }
            
            // Check if seat is already booked
            if (bookedSeats.contains(seatChoice)) {
                System.out.println("\n| This seat is already booked. Please select another seat.");
                return;
            }
            
            // Create the booking
            TicketBooking booking = customer.purchaseTicket(showtime, seatChoice);
            
            if (booking != null) {
                allBookings.add(booking);
                System.out.println("\n| Ticket booking created!");
                System.out.println("| Movie: " + booking.getShowtime().getMovie().getTitle());
                System.out.println("| Seat: " + booking.getSeatNumber());
                System.out.println("| Price: RM " + booking.getPrice());

                // Process payment using PaymentProcessor
                Payment payment = Payment.PaymentProcessor.processPayment(booking);
                
                if (payment == null) {
                    // Payment was cancelled
                    System.out.println("| Booking cancelled due to payment cancellation.");
                    booking.cancelBooking();
                    return;
                }
                
                booking.setPayment(payment);
                System.out.println("| Payment status: " + payment.getStatus());
                
                // Add loyalty points
                customer.addPoints(10);
                System.out.println("| You earned 10 loyalty points!");
                System.out.println("| Available seats left: " + (showtime.getAvailableSeats() - 1));
            }
        }
    }
    
    private static void viewCustomerBookings(Customer customer) {
        System.out.println("\n-----+ [ YOUR BOOKINGS ] +-----");
        
        List<TicketBooking> customerBookings = new ArrayList<>();
        for (TicketBooking booking : allBookings) {
            if (booking.getCustomer().getUserID().equals(customer.getUserID())) {
                customerBookings.add(booking);
            }
        }
        
        if (customerBookings.isEmpty()) {
            System.out.println("| You have no bookings yet.");
            return;
        }
        
        for (int i = 0; i < customerBookings.size(); i++) {
            TicketBooking booking = customerBookings.get(i);
            System.out.println("\n| Booking #" + (i + 1));
            System.out.println("| Movie: " + booking.getShowtime().getMovie().getTitle());
            System.out.println("| Date: " + booking.getShowtime().getDate());
            System.out.println("| Time: " + booking.getShowtime().getTime());
            System.out.println("| Hall: " + booking.getShowtime().getHall().getHallNumber());
            System.out.println("| Seat: " + booking.getSeatNumber());
            System.out.println("| Price: RM " + booking.getPrice());
            System.out.println("| Status: " + booking.getStatus());
            
            if (booking.getPayment() != null) {
                System.out.println("| Payment: " + booking.getPayment().getStatus());
                System.out.println("| Payment Method: " + booking.getPayment().getPaymentMethod());
            }
        }
        
        // Add option to cancel a booking
        System.out.print("\n| Enter booking number to cancel (0 to go back): ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        if (choice > 0 && choice <= customerBookings.size()) {
            TicketBooking bookingToCancel = customerBookings.get(choice - 1);
            if (bookingToCancel.cancelBooking()) {
                System.out.println("| Booking cancelled successfully!");
                if (bookingToCancel.getPayment() != null && 
                    bookingToCancel.getPayment().getStatus().equals("Completed")) {
                    System.out.println("| Refund of RM " + bookingToCancel.getPrice() + " will be processed.");
                }
            } else {
                System.out.println("| Failed to cancel booking. It may already be cancelled.");
            }
        }
    }
    
    private static void viewAllBookings(Staff staff) {
        System.out.println("\n-----+ [ ALL BOOKINGS ] +-----");
        
        if (allBookings.isEmpty()) {
            System.out.println("| No bookings in the system yet.");
            return;
        }
        
        for (int i = 0; i < allBookings.size(); i++) {
            TicketBooking booking = allBookings.get(i);
            System.out.println("\n| Booking #" + (i + 1));
            System.out.println("| Customer: " + booking.getCustomer().getName());
            System.out.println("| Movie: " + booking.getShowtime().getMovie().getTitle());
            System.out.println("| Date: " + booking.getShowtime().getDate());
            System.out.println("| Time: " + booking.getShowtime().getTime());
            System.out.println("| Hall: " + booking.getShowtime().getHall().getHallNumber());
            System.out.println("| Seat: " + booking.getSeatNumber());
            System.out.println("| Price: RM " + booking.getPrice());
            System.out.println("| Status: " + booking.getStatus());
            
            if (booking.getPayment() != null) {
                System.out.println("| Payment: " + booking.getPayment().getStatus());
                System.out.println("| Payment Method: " + booking.getPayment().getPaymentMethod());
            }
        }
        
        // Staff can cancel any booking
        System.out.print("\n| Enter booking number to cancel (0 to go back): ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        if (choice > 0 && choice <= allBookings.size()) {
            TicketBooking bookingToCancel = allBookings.get(choice - 1);
            if (bookingToCancel.cancelBooking()) {
                System.out.println("| Booking cancelled successfully!");
                if (bookingToCancel.getPayment() != null && 
                    bookingToCancel.getPayment().getStatus().equals("Completed")) {
                    System.out.println("| Refund of RM " + bookingToCancel.getPrice() + " will be processed.");
                }
            } else {
                System.out.println("| Failed to cancel booking. It may already be cancelled.");
            }
        }
    }
    
    // Adding the missing manageMovies method
    private static void manageMovies(Staff staff) {
        System.out.println("\n-----+ [ MANAGE MOVIES ] +-----");
        System.out.println("| 1. Add New Movie");
        System.out.println("| 2. View All Movies");
        System.out.println("| 0. Back to Main Menu");
        System.out.print("| Please select an option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        switch (choice) {
            case 1:
                addNewMovie(staff);
                break;
            case 2:
                viewAllMovies(staff);
                break;
            case 0:
                return;
            default:
                System.out.println("| Invalid option. Please try again.");
        }
    }
    
    private static void addNewMovie(Staff staff) {
        System.out.println("\n----- ADD NEW MOVIE -----");
        System.out.print("| Title: ");
        String title = scanner.nextLine();
        System.out.print("| Genre: ");
        String genre = scanner.nextLine();
        System.out.print("| Duration (minutes): ");
        int duration = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        int newMovieID = movies.size() + 1;
        Movie newMovie = new Movie(newMovieID, title, genre, duration);
        
        System.out.print("| Director: ");
        newMovie.setDirector(scanner.nextLine());
        System.out.print("| Rating: ");
        newMovie.setRating(scanner.nextLine());
        
        // Add cast members
        boolean addingCast = true;
        while (addingCast) {
            System.out.print("| Add cast member (or 'done' to finish): ");
            String castMember = scanner.nextLine();
            if (castMember.equalsIgnoreCase("done")) {
                addingCast = false;
            } else {
                newMovie.addToCast(castMember);
            }
        }
        
        movies.add(newMovie);
        System.out.println("| Movie added successfully!");
    }
    
    private static void viewAllMovies(Staff staff) {
        System.out.println("\n-----+ [ ALL MOVIES ] +-----");
        for (Movie movie : movies) {
            System.out.println("\n| " + movie.getTitle());
            System.out.println("| ID: " + movie.getMovieID());
            System.out.println("| Genre: " + movie.getGenre());
            System.out.println("| Duration: " + movie.getDuration() + " minutes");
            System.out.println("| Director: " + movie.getDirector());
            System.out.println("| Rating: " + movie.getRating());
            System.out.println("| Cast: " + String.join(", ", movie.getCast()));
        }
    }
    
    private static void manageShowtimes(Staff staff) {
        System.out.println("\n-----+ [ MANAGE SHOWTIMES ] +-----");
        System.out.println("| 1. Add New Showtime");
        System.out.println("| 2. View All Showtimes");
        System.out.println("| 0. Back to Main Menu");
        System.out.print("| Please select an option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        switch (choice) {
            case 1:
                addNewShowtime(staff);
                break;
            case 2:
                viewAllShowtimes(staff);
                break;
            case 0:
                return;
            default:
                System.out.println("| Invalid option. Please try again.");
        }
    }
    
    private static void addNewShowtime(Staff staff) {
        System.out.println("\n-----+ [ ADD NEW SHOWTIME ] +-----");
        
        // Select movie
        System.out.println("| Available Movies:");
        for (int i = 0; i < movies.size(); i++) {
            System.out.println((i + 1) + ". " + movies.get(i).getTitle());
        }
        System.out.print("| Select movie: ");
        int movieChoice = scanner.nextInt();
        scanner.nextLine(); // consume newline
        Movie selectedMovie = movies.get(movieChoice - 1);
        
        // Select hall
        System.out.println("\n| Available Halls:");
        for (int i = 0; i < halls.size(); i++) {
            System.out.println("| " + (i + 1) + ". Hall " + halls.get(i).getHallNumber() + 
                             " (Capacity: " + halls.get(i).getCapacity() + ")");
        }
        System.out.print("| Select hall: ");
        int hallChoice = scanner.nextInt();
        scanner.nextLine(); // consume newline
        Hall selectedHall = halls.get(hallChoice - 1);
        
        // Enter date and time
        System.out.print("| Date (YYYY-MM-DD): ");
        String date = scanner.nextLine();
        System.out.print("| Time (HH:MM): ");
        String time = scanner.nextLine();
        
        // Create new showtime
        int newShowtimeID = showtimes.size() + 1;
        Showtime newShowtime = new Showtime(newShowtimeID, selectedMovie, date, time, selectedHall);
        showtimes.add(newShowtime);
        
        System.out.println("| Showtime added successfully!");
    }
    
    private static void viewAllShowtimes(Staff staff) {
        System.out.println("\n-----+ [ ALL SHOWTIMES ] +-----");
        for (Showtime st : showtimes) {
            System.out.println("\n| Movie: " + st.getMovie().getTitle());
            System.out.println("| Showtime ID: " + st.getShowtimeID());
            System.out.println("| Date: " + st.getDate());
            System.out.println("| Time: " + st.getTime());
            System.out.println("| Hall: " + st.getHall().getHallNumber());
            System.out.println("| Available Seats: " + st.getAvailableSeats());
        }
    }
    
    private static Seat findSeat(Hall hall, String seatNumber) {
        for (Seat seat : hall.getSeats()) {
            if (seat.getSeatNumber().equalsIgnoreCase(seatNumber)) {
                return seat;
            }
        }
        return null;
    }
}