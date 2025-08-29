
package Liberary_Book_Tracker;

import java.util.ArrayList;

public class Liberary {
    private ArrayList<Book> arr;

    public Liberary() {
        arr = new ArrayList<>();
    }
    public boolean addBook(String name, String author) {
        try {
            arr.add(new Book(name, author));
        } catch (Exception ex) {
            System.out.println("Exception happened at the time of adding the book");
            return false;
        }
        return true;
    }

    public void displayBooks() {
        if (arr.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }
        for (int i = 0; i < arr.size(); i++) {
            System.out.println((i + 1) + ". " + arr.get(i).getBookName() + " by " + arr.get(i).getAuthorName());
        }
    }

    public void showBorrowBook() {
        if (arr.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        boolean found = false;
        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i).isBorrowed()) {
                System.out.println((i + 1) + ". " + arr.get(i).getBookName());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No borrowed books.");
        }
    }

    public void returnBook(int indexOfBook) {
        if (!(indexOfBook >= 0 && indexOfBook < arr.size())) return;
        arr.get(indexOfBook).setBorrowedStatus(false);
    }

    public boolean borrowBook(int indexOfBook) {
        if (!(indexOfBook >= 0 && indexOfBook < arr.size())) return false;
        arr.get(indexOfBook).setBorrowedStatus(true);
        return true;
    }
}