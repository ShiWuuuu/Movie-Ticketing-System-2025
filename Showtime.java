import java.util.HashMap;
import java.util.Map;

public class Showtime {
    private int showtimeID;
    private Movie movie;
    private String date;
    private String time;
    private Hall hall;
    private Map<String, Boolean> seatAvailability; // Track seat availability for THIS showtime

    public Showtime(int showtimeID, Movie movie, String date, String time, Hall hall) {
        this.showtimeID = showtimeID;
        this.movie = movie;
        this.date = date;
        this.time = time;
        this.hall = hall;
        
        // Initialize seat availability map for this showtime
        this.seatAvailability = new HashMap<>();
        for (Seat seat : hall.getSeats()) {
            seatAvailability.put(seat.getSeatNumber(), true); // All seats start as available
        }
    }

    // Getters and setters
    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public int getShowtimeID() {
        return showtimeID;
    }

    public void setShowtimeID(int id) {
        this.showtimeID = id;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public Hall getHall() {
        return hall;
    }

    public void setHall(Hall hall) {
        this.hall = hall;
    }

    public int getAvailableSeats() {
        int count = 0;
        for (Boolean available : seatAvailability.values()) {
            if (available) {
                count++;
            }
        }
        return count;
    }

    // Showtime operations
    public boolean reserveSeat() {
        // Find any available seat
        for (Map.Entry<String, Boolean> entry : seatAvailability.entrySet()) {
            if (entry.getValue()) {
                // Mark seat as unavailable for this showtime
                seatAvailability.put(entry.getKey(), false);
                return true;
            }
        }
        return false;
    }
    
    // Reserve a specific seat by seat number
    public boolean reserveSeat(String seatNumber) {
        if (seatAvailability.containsKey(seatNumber) && seatAvailability.get(seatNumber)) {
            seatAvailability.put(seatNumber, false);
            return true;
        }
        return false;
    }
    
    // Release a previously reserved seat
    public boolean releaseSeat(String seatNumber) {
        if (seatAvailability.containsKey(seatNumber) && !seatAvailability.get(seatNumber)) {
            seatAvailability.put(seatNumber, true);
            return true;
        }
        return false;
    }

    public boolean checkSeatAvailability() {
        return getAvailableSeats() > 0;
    }
    
    // Check if a specific seat is available
    public boolean isSeatAvailable(String seatNumber) {
        return seatAvailability.containsKey(seatNumber) && seatAvailability.get(seatNumber);
    }
    
    // Get a seat object by seat number
    public Seat getSeat(String seatNumber) {
        for (Seat seat : hall.getSeats()) {
            if (seat.getSeatNumber().equals(seatNumber)) {
                return seat;
            }
        }
        return null;
    }
}