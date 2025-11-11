package Exceptions;

public class WrongTableNameException  extends Exception {
  public WrongTableNameException(){
    super("Неправильно введено название плейлиста");
  }

  public WrongTableNameException(String message) {
    super(message);
  }
}
