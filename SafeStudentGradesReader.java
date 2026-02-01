import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SafeStudentGradesReader {
    public static void main(String[] args) {
        String filePath = "grades.txt"; // File in same folder
        int lineNumber = 1; // Global line number
        int totalStudents = 0;

        System.out.println("Reading student grades from file...\n");

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    // Split the line by comma (Name, Grade)
                    String[] parts = line.split(",");
                    String name = parts[0].trim();
                    String grade = parts[1].trim();
                    System.out.println(lineNumber + ". " + name + " - " + grade);
                    totalStudents++;
                } catch (ArrayIndexOutOfBoundsException e) {
                    // Handle malformed line gracefully with numbering
                    System.err.println(lineNumber + ". Warning: Skipping malformed line: \"" + line + "\"");
                }
                lineNumber++; // Increment line number for every line read
            }
        } catch (IOException e) {
            // Fail-safe: File missing or unreadable
            System.err.println("Error reading file: " + e.getMessage());
        }

        System.out.println("\nTotal students read: " + totalStudents);
        System.out.println("Program finished safely.");
    }
}
