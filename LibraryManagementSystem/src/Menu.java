import java.util.Scanner;
// This class displays the menu and processes user input
public class Menu {
    // Displays the main menu
    public static void displayMenu() {

        System.out.println("\n===== Library Management System =====");
        System.out.println("1. Add Patron");
        System.out.println("2. Remove Patron");
        System.out.println("3. Display Patrons");
        System.out.println("4. Load From File");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
    }

    public static void handleUserInput(LibrarySystem library) {

        Scanner scanner = new Scanner(System.in);

        int choice;

        do {

            displayMenu();
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    // Add new patron
                    System.out.print("Enter ID (7 digits): ");
                    String id = scanner.nextLine();

                    if (!id.matches("\\d{7}")) {
                        System.out.println("Invalid ID.");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Address: ");
                    String address = scanner.nextLine();

                    library.addPatron(
                            new Patron(id, name, address));
                    break;

                case 2:

                    System.out.print("Enter ID to remove: ");
                    String removeId = scanner.nextLine();

                    library.removePatron(removeId);
                    break;

                case 3:

                    library.displayPatrons();
                    break;

                case 4:

                    System.out.print("Enter file name: ");
                    String fileName = scanner.nextLine();

                    FileHandler.loadFile(fileName, library);
                    break;

                case 5:

                    System.out.println("Goodbye!");
                    break;

                default:

                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        scanner.close();
    }
}