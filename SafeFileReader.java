import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SafeFileReader {
    public static void main(String[] args) {
        String filePath = "example.txt"; // File in same folder

        // Line counter
        int lineNumber = 1;

        // Using try-with-resources for safe file reading
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(lineNumber + ". " + line); // Print line number
                lineNumber++;
            }
        } catch (IOException e) {
            // Fail-safe error handling
            System.err.println("Error reading file: " + e.getMessage());
        }

        System.out.println("Program continues safely even if the file read failed.");
    }
}
