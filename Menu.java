import java.util.List;
import java.util.Scanner;

public class Menu {
    private UserLibrary library;
    private BookCatalog catalog;
    private Scanner input;
    private boolean running;

    public Menu() {
        library = new UserLibrary();
        catalog = new BookCatalog();
        input = new Scanner(System.in);
        running = true;
    } // end Menu

    public void displayWelcome() {
        System.out.println("==================================");
        System.out.println(" Ethan's Marvelous Book Emporium");
        System.out.println("==================================");
        System.out.println("Keep track of books you want to read and books you have finished.");
    } // end displayWelcome

    public String displayMainMenu() {
        System.out.println("\nMain Menu");
        System.out.println("0) Search for books");
        System.out.println("1) Popular books");
        System.out.println("2) To Be Read list");
        System.out.println("3) Already Read list");
        System.out.println("4) Exit");
        System.out.print("Choose an option: ");
        return input.nextLine();
    } // end displayMainMenu

    public void searchBookMenu() {
        System.out.println("\nSearch Books");
        System.out.println("0) Search by title");
        System.out.println("1) Search by author");
        System.out.println("2) Search by ISBN");
        System.out.println("3) Search by series");
        System.out.println("4) Search all fields");
        System.out.print("Choose a search type: ");
        String choice = input.nextLine();

        System.out.print("Enter your search: ");
        String term = input.nextLine();

        List<Book> results;

        if (choice.equals("0")) {
            results = catalog.searchByTitle(term);
        } else if (choice.equals("1")) {
            results = catalog.searchByAuthor(term);
        } else if (choice.equals("2")) {
            results = catalog.searchByISBN(term);
        } else if (choice.equals("3")) {
            results = catalog.searchBySeries(term);
        } else if (choice.equals("4")) {
            results = catalog.searchBooks(term);
        } else {
            System.out.println("Invalid search option.");
            return;
        } // end if else statements

        catalog.displayBooks(results);

        if (!results.isEmpty()) {
            System.out.print("\nEnter a book number to add to a list, or 0 to return: ");
            int selection = readNumber();

            if (selection > 0 && selection <= results.size()) {
                Book selectedBook = results.get(selection - 1);
                bookActionMenu(selectedBook);
            } else if (selection != 0) {
                System.out.println("Invalid book number.");
            } // end nested if else statement
        } // end if statement
    } // end searchBookMenu

    public void popularBooksMenu() {
        List<Book> results = catalog.getPopularBooks();
        catalog.displayBooks(results);

        if (!results.isEmpty()) {
            System.out.print("\nEnter a book number to add to your TBR list, or 0 to return: ");
            int selection = readNumber();

            if (selection > 0 && selection <= results.size()) {
                library.addToTBR(results.get(selection - 1));
            } else if (selection != 0) {
                System.out.println("Invalid book number.");
            } // end nested if else statement
        } // end if statement
    } // end popularBooksMenu

    public void tbrMenu() {
        library.displayTBR();
        System.out.print("\nEnter the number of a book to remove, or 0 to return: ");
        int selection = readNumber();

        if (selection > 0) {
            library.removeFromTBR(selection - 1);
        } // end if statement
    } // end tbrMenu

    public void readBooksMenu() {
        library.displayRead();
        System.out.print("\nEnter the number of a book to remove, or 0 to return: ");
        int selection = readNumber();

        if (selection > 0) {
            library.removeFromRead(selection - 1);
        } // end if statement
    } // end readBookseMenu

    public void handleUserInput() {
        displayWelcome();

        while (running) {
            String choice = displayMainMenu();

            if (choice.equals("0")) {
                searchBookMenu();
            } else if (choice.equals("1")) {
                popularBooksMenu();
            } else if (choice.equals("2")) {
                tbrMenu();
            } else if (choice.equals("3")) {
                readBooksMenu();
            } else if (choice.equals("4")) {
                exitProgram();
            } else {
                System.out.println("Please enter a number from 0 to 4.");
            } // end if else statements
        } // end while loop
    } // end handleUserInput

    public void exitProgram() {
        running = false;
        System.out.println("Thanks for using Ethan's Fantastical Book Emporium. Goodbye!");
    } // end exitProgram

    private void bookActionMenu(Book book) {
        System.out.println("\n0) Add to TBR");
        System.out.println("1) Add to Already Read");
        System.out.println("2) Return");
        System.out.print("Choose an option: ");
        String choice = input.nextLine();

        if (choice.equals("0")) {
            library.addToTBR(book);
        } else if (choice.equals("1")) {
            library.addToRead(book);
        } else if (!choice.equals("2")) {
            System.out.println("Invalid option.");
        } // end if else statement
    } // end bookActionMenu

    private int readNumber() {
        String value = input.nextLine();

        if (value.matches("\\d+")) {
            return Integer.parseInt(value);
        } // ned if statement

        return -1;
    } // end readNumber
} // end Menu class
