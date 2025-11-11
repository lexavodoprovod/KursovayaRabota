package Exceptions;

public class UnexpectedNumberException extends Exception {
  public UnexpectedNumberException(){
    super("Введите корректное число!");
  }

  public UnexpectedNumberException(String message) {
    super(message);
  }
}
