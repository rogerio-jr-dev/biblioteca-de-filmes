package exceptions;

public class FilmNotFound extends RuntimeException {
    public FilmNotFound(String message) {
        super(message);
    }
}
