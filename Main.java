import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) throws MyException {
        // Thread.sleep(1000);
        // System.out.println("Hello, World!");

        CheckedExceptionPropagation obj = new CheckedExceptionPropagation();
        try {
            obj.processFile(); // Exception propagates to main
        } catch (FileNotFoundException e) {
            throw new MyException("Exception caught in main: ", e);
        }
    }
}