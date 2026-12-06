/**
 * Class: CMSC203
 * Assignment: 6
 * Student: Arbaz Saghir
 * Description: Reports input that cannot be accepted.
 * Platform/compiler: Java 21
 */
import java.util.InputMismatchException;

public class CustomInputMismatchException extends InputMismatchException {
    public CustomInputMismatchException(String message) {
        super(message);
    }
}
