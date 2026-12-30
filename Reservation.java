import java.util.*;

public class Reservation {
    private int id, showtimeId;
    private String customerName;
    private ArrayList<String> seats;
    private double totalPrice;
    public int getId() {
        return id;
    }
    public int getShowtimeId() {
        return showtimeId;
    }
    public String getCustomerName() {
        return customerName;
    }
    public ArrayList<String> getSeats() {
        return seats;
    }
    public double getTotalPrice() {
        return totalPrice;
    }
    public Reservation(int id, int showtimeId, String customerName, ArrayList<String> seats, double totalPrice) {
        this.id = id;
        this.showtimeId = showtimeId;
        this.customerName = customerName;
        this.seats = seats;
        this.totalPrice = totalPrice;
    }
    @Override
    public String toString() {
        return "Reservation [id=" + id + ", showtimeId=" + showtimeId + ", customerName=" + customerName + ", seats="
                + seats + ", totalPrice=" + totalPrice + "]";
    }
    
}
