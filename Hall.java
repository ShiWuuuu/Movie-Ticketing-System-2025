import java.util.ArrayList;
import java.util.List;

public class Hall {
    private int hallNumber;
    private int capacity;
    private List<Seat> seats;

    public Hall(int hallNumber, int capacity) {
        this.hallNumber = hallNumber;
        this.capacity = capacity;
        this.seats = new ArrayList<>();
    }

    // Getters and setters
    public int getHallNumber() {
        return hallNumber;
    }

    public void setHallNumber(int number) {
        this.hallNumber = number;
    }

    public List<Seat> getSeats() {
        return seats;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    // Hall operations
    public void addSeat(Seat seat) {
        if (seats.size() < capacity) {
            seats.add(seat);
        }
    }

    public Seat findAvailableSeat() {
        for (Seat seat : seats) {
            if (seat.isAvailable()) {
                return seat;
            }
        }
        return null;
    }

    public int countAvailableSeats() {
        int count = 0;
        for (Seat seat : seats) {
            if (seat.isAvailable()) {
                count++;
            }
        }
        return count;
    }
}
