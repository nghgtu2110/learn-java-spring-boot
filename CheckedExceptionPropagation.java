import java.io.FileInputStream;
import java.io.FileNotFoundException;


public class CheckedExceptionPropagation {

    void readFile() throws FileNotFoundException {
        FileInputStream file = new FileInputStream("nonexistent.txt"); // FileNotFoundException
    }

    void processFile() throws FileNotFoundException {
        readFile(); // Exception propagates to processFile
    }
}
