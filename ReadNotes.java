import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class ReadNotes {
    public static void main(String[] args) {
        try {
            FileReader reader = new FileReader("notes.txt");
            BufferedReader br = new BufferedReader(reader);

            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}