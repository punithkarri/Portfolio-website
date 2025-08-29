package Library_Book_Tracker;

import java.util.Scanner;

public class Executor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();

        while (true) {
            System.out.println("Library Menu");
            System.out.println("1. Show books");
            System.out.println("2. Return books");
            System.out.println("3. Borrow book");

            int ch = sc.nextInt();
            switch (ch) {
                case 1:
                    lib.displayBooks();
                    break;

                case 2:
                    lib.showBorrowedBooks();
                    System.out.println("Which book are you returning? ");
                    int ind = sc.nextInt();
                    lib.returnBook(ind);
                    break;

                case 3:
                    lib.displayBooks();
                    System.out.println("Enter the index of the book you want to borrow: ");
                    int ind2 = sc.nextInt();
                    if (lib.borrowBook(ind2)) {
                        System.out.println("Book has been issued.");
                    } else {
                        System.out.println("Book cannot be issued.");
                    }
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }

            System.out.println("Do you want to continue? (1 for Yes / 0 for No)");
            ch = sc.nextInt();
            if (ch != 1) break;
        }
        sc.close();
    }
}
