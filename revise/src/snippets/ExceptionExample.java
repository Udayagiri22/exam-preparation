package snippets;

import java.io.IOException;

class InvalidIOException extends Exception {
    public InvalidIOException(String message) {
        super(message);
    }
}
public class ExceptionExample { 

    public static void main(String[] args) { 

        try { 

            int a = 5 / 0; 

        } catch (Exception e) { 

            System.out.println("IO error"); 

        } 

    } 

} 
