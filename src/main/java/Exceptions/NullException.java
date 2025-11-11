package Exceptions;

public class NullException extends Exception {
    public NullException(){
        super("Неправильно введены данные трека!!!");
    }

    public NullException(String message) {
        super(message);
    }
}
