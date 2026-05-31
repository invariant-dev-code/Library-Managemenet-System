import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Book> books = new ArrayList<>();
        Scanner scn = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Show Books");
            System.out.println("4. Borrow Book");
            System.out.println("5. Return Book");
            System.out.println("6. Search book by ID");
            System.out.println("7. Search book by Title)");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = scn.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = scn.nextInt();

                    scn.nextLine(); // clear buffer

                    System.out.print("Enter Book Title: ");
                    String name = scn.nextLine();

                    books.add(new Book(id, name));

                    System.out.println("Book added successfully!");
                    break;

                case 2:
                    System.out.print("Enter Book ID to delete: ");
                    int deleteID = scn.nextInt();

                    boolean foundDelete = false;

                    for (Book book : books) {

                        if (book.getId() == deleteID) {

                            foundDelete = true;

                            books.remove(book);

                            System.out.println("Book deleted successfully!");

                            break;
                        }
                    }
                    if (!foundDelete) {
                        System.out.println("Book not found!");
                    }

                    break;


                case 3:
                    if (books.isEmpty()) {
                        System.out.println("No books found!");
                    } else {
                        for (Book book : books) {
                            book.showBook();
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter Book ID to borrow: ");
                    int borrowId = scn.nextInt();
                    boolean foundBarrow = false;

                    for (Book book : books) {
                        if (book.getId() == borrowId) {
                            foundBarrow = true;
                            if (!book.isBorrowed()) {
                                book.setBorrowed(true);
                                System.out.println("Book borrowed successfully!");
                            } else {
                                System.out.println("This book is already borrowed!");
                            }
                            break;
                        }
                    }
                    if (!foundBarrow) {
                        System.out.println("Book not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Book ID to return: ");
                    int returId = scn.nextInt();
                    boolean foundReturn = false;

                    for (Book book : books) {
                        if (book.getId() == returId) {
                            foundReturn = true;
                            if (book.isBorrowed()) {
                                book.setBorrowed(false);
                                System.out.println("Book returned successfully!");
                            } else {
                                System.out.println("This book is already available!");
                            }
                            break;
                        }
                    }
                    if (!foundReturn) {
                        System.out.println("Book not found!");
                    }
                    break;

                case 6:
                    System.out.print("Enter Book ID to search: ");
                    int searchId = scn.nextInt();

                    boolean foundSearch = false;

                    for (Book book : books) {

                        if (book.getId() == searchId) {
                            foundSearch = true;

                            System.out.println("\nBook Found:");
                            book.showBook();

                            break;
                        }
                    }

                    if (!foundSearch) {
                        System.out.println("Book not found!");
                    }

                    break;

                case 7:
                    System.out.print("Enter book title to search: ");

                    scn.nextLine(); // clear buffer
                    String foundBook = scn.nextLine();

                    boolean found = false;

                    for (Book book : books) {
                        if (book.getTitle().equalsIgnoreCase(foundBook)) {

                            found = true;

                            System.out.println("\nBook Found:");
                            book.showBook();

                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Axtardiginiz kitab movcud deyil movcud deyil");
                    }
                    break;

                case 8:
                    System.out.println("Program closed.");
                    break;
                    
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);
        scn.close();
    }
}
