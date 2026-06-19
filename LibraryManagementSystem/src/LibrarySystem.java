import java.util.ArrayList;
// This class manages all patron records
public class LibrarySystem {
    // ArrayList used to store patrons
    private ArrayList<Patron> patrons = new ArrayList<>();

    public boolean addPatron(Patron patron) {

        for (Patron p : patrons) {
            if (p.getId().equals(patron.getId())) {
                System.out.println("Error: ID already exists.");
                return false;
            }
        }

        patrons.add(patron);
        System.out.println("Patron added successfully.");
        return true;
    }
    // Removes a patron using the ID
    public void removePatron(String id) {

        for (Patron p : patrons) {
            if (p.getId().equals(id)) {
                patrons.remove(p);
                System.out.println("Patron removed.");
                return;
            }
        }
        // If ID is not found
        System.out.println("Patron not found.");
    }

    public void displayPatrons() {

        if (patrons.isEmpty()) {
            System.out.println("No patrons available.");
            return;
        }
        // Print each patron
        for (Patron p : patrons) {
            System.out.println(p);
        }
    }
}
