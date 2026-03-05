import java.util.ArrayList;
import java.util.Scanner;

public class LibraryApp {

    public static void main(String[] args) {

        Inventory inv = new Inventory();
        Scanner input = new Scanner(System.in);
        boolean running = true;

        while (running) {

            System.out.println("\n ---- Library Menu ----");
            System.out.println("1. Add Book");
            System.out.println("2. Are you ready to Borrow a Book?");
            System.out.println("3. Need to Return a Book?");
            System.out.println("4. Let's Search by Title");
            System.out.println("5. View All Books");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            try {
                int choice = Integer.parseInt(input.nextLine());

                switch (choice) {

                    case 1:
                        try {
                            System.out.print("Enter Book ID: ");
                            int id = Integer.parseInt(input.nextLine());

                            System.out.print("Enter Title: ");
                            String title = input.nextLine();

                            System.out.print("Enter Author: ");
                            String author = input.nextLine();

                            System.out.print("Enter ISBN: ");
                            String isbn = input.nextLine();

                            System.out.print("Enter Number of Pages: ");
                            int pages = Integer.parseInt(input.nextLine());

                            Book b = new Book(id, title, author, isbn, pages);
                            inv.addBook(b);

                        } catch (Exception e) {
                            System.out.println("Uh-oh, Something went wrong. Book not added.");
                        }
                        break;

                    case 2:
                        try {
                            System.out.print("Enter Book ID to borrow: ");
                            int borrowId = Integer.parseInt(input.nextLine());

                            if (inv.borrowBook(borrowId)) {
                                System.out.println("Hooray!Book successfully borrowed!");
                            } else {
                                System.out.println("Couldn't borrow the book. Maybe it's not available?");
                            }

                        } catch (Exception e) {
                            System.out.println("Invalid input for borrowing.");
                        }
                        break;

                    case 3:
                        try {
                            System.out.print("Enter Book ID to return: ");
                            int returnId = Integer.parseInt(input.nextLine());

                            if (inv.returnBook(returnId)) {
                                System.out.println("Book successfully returned! Thank you!");
                            } else {
                                System.out.println("That book wasn't borrowed.");
                            }

                        } catch (Exception e) {
                            System.out.println("Invalid input for returning.");
                        }
                        break;

                    case 4:
                        System.out.print("Enter title or part of title: ");
                        String search = input.nextLine();

                        ArrayList<Book> found = inv.searchByTitle(search);

                        if (found.size() == 0) {
                            System.out.println("No matching books found.");
                        } else {
                            System.out.println("Matching books:");
                            for (Book b2 : found) {
                                b2.printBookInfo();
                            }
                        }
                        break;

                    case 5:
                        inv.printAll();
                        break;

                    case 6:
                        System.out.println("Exiting program. Goodbye!");
                        running = false;
                        break;

                    default:
                        System.out.println("Not a valid option. Try again.");
                }

            } catch (Exception e) {
                System.out.println("Please enter a number for the menu.");
            }
        }

        input.close();
    }
}