import java.util.*;

public class ShowTime {

        public static final int TOTAL_SEATS = 30;
        
        private int id,movieid;
        private String date,time;
        private double price;
        private ArrayList<String>bookedSeats;

        public ShowTime(int id, int movieid, String date, String time, double price, ArrayList<String> bookedSeats) {
            this.id = id;
            this.movieid = movieid;
            this.date = date;
            this.time = time;
            this.price = price;
            this.bookedSeats = bookedSeats;
        }

        public ShowTime(int id, int movieid, String date, String time, double price) {
            this(id, movieid, date, time, price, new ArrayList<>());
        }

        public int getId() {
            return id;
        }

        public int getMovieid() {
            return movieid;
        }

        public String getDate() {
            return date;
        }

        public String getTime() {
            return time;
        }

        public double getPrice() {
            return price;
        }

        public ArrayList<String> getBookedSeats() {
            return bookedSeats;
        }
        public boolean isSeatAvailable(String seat) {
            return !bookedSeats.contains(seat);
        }
        public boolean isSeatBooked(String seat) {
            return bookedSeats.contains(seat);
        }
        public void bookSeat(String seat) {
            bookedSeats.add(seat);
        }
        public void releaseSeat(ArrayList<String> seats) {
            bookedSeats.removeAll(seats);
        }
        public int getAvailableSeats(){
            return TOTAL_SEATS - bookedSeats.size();
        }

}
