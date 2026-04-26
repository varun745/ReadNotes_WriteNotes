import java.io.FileWriter;
import java.io.IOException;

public class WriteNotes {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("notes.txt");

            writer.write("This is my first note.\n");
            writer.write("Java File Handling is easy.\n");
            writer.write("Practice daily to improve.");

            writer.close();
            System.out.println("Notes written successfully!");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}