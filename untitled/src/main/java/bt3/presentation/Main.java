package bt3.presentation;

import bt3.dao.BookManager;
import bt3.entity.Book;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final BookManager bookManager = new BookManager();

    public static void main(String[] args) {
        int choice;

        do {
            showMenu();

            try {
                System.out.print("Enter your choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        addBook();
                        break;

                    case 2:
                        updateBook();
                        break;

                    case 3:
                        deleteBook();
                        break;

                    case 4:
                        findBooksByAuthor();
                        break;

                    case 5:
                        listAllBooks();
                        break;

                    case 0:
                        System.out.println("Exit program.");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                        break;
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a number!");
                choice = -1;
            }

        } while (choice != 0);
    }

    private static void showMenu() {
        System.out.println("\n========== LIBRARY BOOK MANAGEMENT MENU ==========");
        System.out.println("1. Add book");
        System.out.println("2. Update book");
        System.out.println("3. Delete book");
        System.out.println("4. Find books by author");
        System.out.println("5. List all books");
        System.out.println("0. Exit");
        System.out.println("==================================================");
    }

    private static void addBook() {
        try {
            System.out.print("Enter title: ");
            String title = sc.nextLine();

            System.out.print("Enter author: ");
            String author = sc.nextLine();

            System.out.print("Enter published year: ");
            int publishedYear = Integer.parseInt(sc.nextLine());

            System.out.print("Enter price: ");
            double price = Double.parseDouble(sc.nextLine());

            if (title.trim().isEmpty() || author.trim().isEmpty()) {
                System.out.println("Title and author cannot be empty!");
                return;
            }

            if (publishedYear <= 0) {
                System.out.println("Published year must be greater than 0!");
                return;
            }

            if (price <= 0) {
                System.out.println("Price must be greater than 0!");
                return;
            }

            Book book = new Book(title, author, publishedYear, price);

            boolean result = bookManager.addBook(book);

            if (result) {
                System.out.println("Book added successfully!");
            } else {
                System.out.println("Failed to add book!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Published year and price must be valid numbers!");
        }
    }

    private static void updateBook() {
        try {
            System.out.print("Enter book ID to update: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter new title: ");
            String title = sc.nextLine();

            System.out.print("Enter new author: ");
            String author = sc.nextLine();

            System.out.print("Enter new published year: ");
            int publishedYear = Integer.parseInt(sc.nextLine());

            System.out.print("Enter new price: ");
            double price = Double.parseDouble(sc.nextLine());

            if (title.trim().isEmpty() || author.trim().isEmpty()) {
                System.out.println("Title and author cannot be empty!");
                return;
            }

            if (publishedYear <= 0) {
                System.out.println("Published year must be greater than 0!");
                return;
            }

            if (price <= 0) {
                System.out.println("Price must be greater than 0!");
                return;
            }

            Book book = new Book(title, author, publishedYear, price);

            boolean result = bookManager.updateBook(id, book);

            if (result) {
                System.out.println("Book updated successfully!");
            } else {
                System.out.println("Failed to update book!");
            }

        } catch (NumberFormatException e) {
            System.out.println("ID, published year and price must be valid numbers!");
        }
    }

    private static void deleteBook() {
        try {
            System.out.print("Enter book ID to delete: ");
            int id = Integer.parseInt(sc.nextLine());

            boolean result = bookManager.deleteBook(id);

            if (result) {
                System.out.println("Book deleted successfully!");
            } else {
                System.out.println("Failed to delete book!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Book ID must be a number!");
        }
    }

    private static void findBooksByAuthor() {
        System.out.print("Enter author name to search: ");
        String author = sc.nextLine();

        if (author.trim().isEmpty()) {
            System.out.println("Author name cannot be empty!");
            return;
        }

        List<Book> books = bookManager.findBooksByAuthor(author);

        System.out.println("\n================ SEARCH RESULT ================");
        printBookHeader();

        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }

        for (Book book : books) {
            System.out.println(book);
        }
    }

    private static void listAllBooks() {
        List<Book> books = bookManager.listAllBooks();

        System.out.println("\n================ BOOK LIST ================");
        printBookHeader();

        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }

        for (Book book : books) {
            System.out.println(book);
        }
    }

    private static void printBookHeader() {
        System.out.printf(
                "%-5s %-30s %-25s %-15s %-10s%n",
                "ID", "Title", "Author", "Published Year", "Price"
        );
        System.out.println("--------------------------------------------------------------------------------");
    }
}