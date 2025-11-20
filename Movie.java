import java.util.ArrayList;
import java.util.List;

public class Movie {
    private int movieID;
    private String title;
    private String genre;
    private int duration;
    private String language;
    private String director;
    private String rating;
    private List<String> cast;

    public Movie(int movieID, String title, String genre, int duration) {
        this.movieID = movieID;
        this.title = title;
        this.genre = genre;
        this.duration = duration;
        this.cast = new ArrayList<>();
    }

    // Getters and setters
    public int getMovieID() {
        return movieID;
    }

    public void setMovieID(int id) {
        this.movieID = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public List<String> getCast() {
        return cast;
    }

    public void setCast(List<String> cast) {
        this.cast = cast;
    }

    // Movie operations
    public void addToCast(String actor) {
        cast.add(actor);
    }

    public boolean removeFromCast(String actor) {
        return cast.remove(actor);
    }
}