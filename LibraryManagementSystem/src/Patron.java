// Patron class stores patron information
public class Patron {
    private String id;
    private String name;
    private String address;
    // Constructor
    public Patron(String id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }
    // Returns patron ID
    public String getId() {
        return id;
    }
    // Displays patron information
    @Override
    public String toString() {
        return "ID: " + id +
                "\nName: " + name +
                "\nAddress: " + address +
                "\n";
    }
}