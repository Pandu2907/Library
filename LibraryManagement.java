import java.io.*;
import java.util.*;

public class LibraryManagement {

    private static final String FILE_NAME = "books.txt";
    private static ArrayList<Book> books = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadBooks();
        mainMenu();
        saveBooks();
    }

    // ------------------ MAIN MENU ------------------
    public static void mainMenu() {
        while (true) {
            System.out.println("\n=========== Library Management System ===========");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book");
            System.out.println("4. Display All Books");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1": addBook(); break;
                case "2": removeBook(); break;
                case "3": searchBook(); break;
                case "4": displayBooks(); break;
                case "5": 
                    System.out.println("Exiting... Saving data.");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // ------------------ ADD BOOK ------------------
    public static void addBook() {
        System.out.println("\n--- Add Book ---");

        System.out.print("Enter Book ID: ");
        String id = sc.nextLine().trim();
        if (id.isEmpty()) {
            System.out.println("Error: ID cannot be empty.");
            return;
        }

        // Check duplicate ID
        for (Book b : books) {
            if (b.getId().equalsIgnoreCase(id)) {
                System.out.println("Error: Book with ID already exists.");
                return;
            }
        }

        System.out.print("Enter Title: ");
        String title = sc.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("Error: Title cannot be empty.");
            return;
        }

        System.out.print("Enter Author: ");
        String author = sc.nextLine().trim();
        if (author.isEmpty()) {
            System.out.println("Error: Author cannot be empty.");
            return;
        }

        System.out.print("Enter Year: ");
        String yearStr = sc.nextLine().trim();
        int year;

        try {
            year = Integer.parseInt(yearStr);
        } catch (NumberFormatException e) {
            System.out.println("Error: Year must be a number.");
            return;
        }

        Book newBook = new Book(id, title, author, year);
        books.add(newBook);
        saveBooks();
        System.out.println("Book added successfully!");
    }

    // ------------------ REMOVE BOOK ------------------
    public static void removeBook() {
        System.out.println("\n--- Remove Book ---");
        System.out.print("Enter Book ID to remove: ");
        String id = sc.nextLine().trim();

        Iterator<Book> iterator = books.iterator();
        boolean found = false;

        while (iterator.hasNext()) {
            Book b = iterator.next();
            if (b.getId().equalsIgnoreCase(id)) {
                iterator.remove();
                found = true;
                break;
            }
        }

        if (found) {
            saveBooks();
            System.out.println("Book removed successfully.");
        } else {
            System.out.println("Book not found.");
        }
    }

    // ------------------ SEARCH BOOK ------------------
    public static void searchBook() {
        System.out.println("\n--- Search Book ---");
        System.out.print("Enter keyword (title/author/ID): ");
        String keyword = sc.nextLine().trim().toLowerCase();

        boolean found = false;
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(keyword) || 
                b.getAuthor().toLowerCase().contains(keyword) ||
                b.getId().toLowerCase().equals(keyword)) 
            {
                System.out.println(b);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching books found.");
        }
    }

    // ------------------ DISPLAY BOOKS ------------------
    public static void displayBooks() {
        System.out.println("\n--- All Books ---");

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book b : books) {
            System.out.println(b);
        }
    }

    // ------------------ LOAD BOOKS ------------------
    public static void loadBooks() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return;

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;

            while ((line = reader.readLine()) != null) {
                Book b = Book.fromString(line);
                if (b != null) books.add(b);
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

    // ------------------ SAVE BOOKS ------------------
    public static void saveBooks() {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));

            for (Book b : books) {
                writer.write(b.toString());
                writer.newLine();
            }

            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }
}
