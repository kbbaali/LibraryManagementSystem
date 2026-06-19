import java.io.File;
import java.util.Scanner;
// This class handles loading data from a text file
public class FileHandler {

    public static void loadFile(String fileName, LibrarySystem library) {

        try {
            File file = new File(fileName);
            Scanner input = new Scanner(file);

            while (input.hasNextLine()) {

                String line = input.nextLine();
                String[] parts = line.split("-");

                if (parts.length == 3) {

                    String id = parts[0].trim();
                    String name = parts[1].trim();
                    String address = parts[2].trim();

                    library.addPatron(
                            new Patron(id, name, address));
                } else {
                    System.out.println("Invalid record: " + line);
                }
            }
// Close scanner
            input.close();

        } catch (Exception e) {
            System.out.println("File not found.");
        }
    }
}