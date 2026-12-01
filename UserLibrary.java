import java.util.ArrayList;
import java.util.List;

public class UserLibrary {
    private List<Book> tbrList;
    private List<Book> readList;

    public UserLibrary() {
        tbrList = new ArrayList<>();
        readList = new ArrayList<>();
    } // end UserLibrary

    public void addToTBR(Book book) {
        tbrList.add(book);
        System.out.println(book.getTitle() + " added to your TBR list.");
    } // end addToTBR

    public void removeFromTBR(int index) {
        if (index >= 0 && index < tbrList.size()) {
            Book removed = tbrList.remove(index);
            System.out.println(removed.getTitle() + " removed from your TBR list.");
        } else {
            System.out.println("Invalid book number.");
        } // end if else statement
    } // end removeFromTBR

    public void addToRead(Book book) {
        readList.add(book);
        System.out.println(book.getTitle() + " added to your read list.");
    } // end addToRead

    public void removeFromRead(int index) {
        if (index >= 0 && index < readList.size()) {
            Book removed = readList.remove(index);
            System.out.println(removed.getTitle() + " removed from your read list.");
        } else {
            System.out.println("Invalid book number.");
        } // end if else statement
    } // end removeFromRead

    public void displayTBR() {
        displayBookList(tbrList, "To Be Read");
    } // end displayTBR

    public void displayRead() {
        displayBookList(readList, "Already Read");
    } // end displayRead

    private void displayBookList(List<Book> books, String listName) {
        System.out.println("\n" + listName);

        if (books.isEmpty()) {
            System.out.println("No books in this list.");
        } else {
            for (int i = 0; i < books.size(); i++) {
                System.out.println((i + 1) + ". " + books.get(i).getBookDetails());
                System.out.println();
            } // end nested for loop
        } // end if else statement
    } // end displayBokList
} // end UserLibrary class
