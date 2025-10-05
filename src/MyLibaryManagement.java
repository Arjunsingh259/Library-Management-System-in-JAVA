import java.util.ArrayList;
import java.util.Scanner;

class Book {
    String id;
    String title;
    String author;
    boolean isAvailable;

    public Book(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Title: " + title + " | Author: " + author +
                " | Available: " + (isAvailable ? "Yes" : "No");
    }
}

class User {
    String id;
    String name;
    ArrayList<Book> checkedOutBooks;

    public User(String id, String name) {
        this.id = id;
        this.name = name;
        this.checkedOutBooks = new ArrayList<>();
    }
}

public class MyLibaryManagement {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        MyLibaryManagement system = new MyLibaryManagement();
        system.run();
    }

    private void run() {
        while (true) {
            System.out.println("\n=== BookNest ===");
            System.out.println("1. Add Book");
            System.out.println("2. Search Books");
            System.out.println("3. Checkout Book");
            System.out.println("4. Return Book");
            System.out.println("5. Register User");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    searchBooks();
                    break;
                case 3:
                    checkoutBook();
                    break;
                case 4:
                    returnBook();
                    break;
                case 5:
                    registerUser();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void addBook() {
        System.out.print("Enter Book ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Author: ");
        String author = scanner.nextLine();

        books.add(new Book(id, title, author));
        System.out.println("Book added successfully!");
    }

    private void searchBooks() {
        System.out.print("Search by (1. Title, 2. Author): ");
        int searchType = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter search term: ");
        String term = scanner.nextLine().toLowerCase();

        for (Book book : books) {
            if ((searchType == 1 && book.title.toLowerCase().contains(term)) ||
                    (searchType == 2 && book.author.toLowerCase().contains(term))) {
                System.out.println(book);
            }
        }
    }

    private void checkoutBook() {
        System.out.print("Enter Book ID to checkout: ");
        String bookId = scanner.nextLine();

        Book book = findBookById(bookId);
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (!book.isAvailable) {
            System.out.println("Book is already checked out!");
            return;
        }

        book.isAvailable = false;
        System.out.println("Book checked out successfully!");
    }

    private void returnBook() {
        System.out.print("Enter Book ID to return: ");
        String bookId = scanner.nextLine();

        Book book = findBookById(bookId);
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (book.isAvailable) {
            System.out.println("Book was not checked out!");
            return;
        }

        book.isAvailable = true;
        System.out.println("Book returned successfully!");
    }

    private void registerUser() {
        System.out.print("Enter User ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        users.add(new User(id, name));
        System.out.println("User registered successfully!");
    }

    private Book findBookById(String id) {
        for (Book book : books) {
            if (book.id.equals(id)) {
                return book;
            }
        }
        return null;
    }
}