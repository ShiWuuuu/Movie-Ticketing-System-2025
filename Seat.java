import java.util.Objects;

public class Seat {
    private String seatNumber;
    private boolean isAvailable;
    private String row;
    private int column;

    public Seat(String seatNumber, String row, int column) {
        this.seatNumber = seatNumber;
        this.row = row;
        this.column = column;
        this.isAvailable = true;
    }

    // Getters and setters
    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String number) {
        this.seatNumber = number;
    }

    public String getRow() {
        return row;
    }

    public void setRow(String row) {
        this.row = row;
    }

    public int getColumn() {
        return column;
    }

    public void setColumn(int column) {
        this.column = column;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    // Seat operations
    public void reserveSeat() {
        if (isAvailable) {
            isAvailable = false;
        }
    }

    public void releaseSeat() {
        isAvailable = true;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Seat other = (Seat) obj;
        return seatNumber.equals(other.seatNumber) && 
               row.equals(other.row) && 
               column == other.column;
    }

    @Override
    public int hashCode() {
        return Objects.hash(seatNumber, row, column);
    }
}