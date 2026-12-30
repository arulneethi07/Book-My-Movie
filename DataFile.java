import java.io.Serializable;
import java.util.*;
public class DataFile implements Serializable{
    private ArrayList<Movie> movies = new ArrayList<>();
    private ArrayList<ShowTime> showTimes = new ArrayList<>();
    private ArrayList<Reservation> reservations = new ArrayList<>();
    public ArrayList<Movie> getMovies() {
        return movies;
    }
    public ArrayList<ShowTime> getShowTimes() {
        return showTimes;
    }
    public ArrayList<Reservation> getReservations() {
        return reservations;
    }
    
}
