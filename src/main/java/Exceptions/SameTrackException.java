package Exceptions;

public class SameTrackException extends Exception {
    public SameTrackException(){
        super("Такой трек уже существует!");
    }

    public SameTrackException(String message) {
        super(message);
    }
}
