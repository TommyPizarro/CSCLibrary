import java.util.ArrayList;

public class Inventory {

    // list of books we have and list of borrowed books
    private ArrayList<Book> mainList;
    private ArrayList<Book> borrowedList;

    public Inventory() {
        mainList = new ArrayList<>();
        borrowedList = new ArrayList<>();
    }
    // adds a book to the main list
    public void addBook(Book b) {
        mainList.add(b);
        System.out.println("Congrats! Book added to the library!");
    }
    // borrow a book by id
    public boolean borrowBook(int id) {
        for (Book b : mainList) {
            if (b.getId() == id) {
                borrowedList.add(b);
                mainList.remove(b);
                return true;
            }
        }
        return false;
    }
    // return a book by id
    public boolean returnBook(int id) {
        for (Book b : borrowedList) {
            if (b.getId() == id) {
                mainList.add(b);
                borrowedList.remove(b);
                return true;
            }
        }
        return false;
    }
    // print all books in the main inventory
    public void printAll() {
        if (mainList.size() == 0) {
            System.out.println("Oh no! No books available right now.");
        } else {
            for (Book b : mainList) {
                b.printBookInfo();
            }
        }
    }

    // search for books by title 
    public ArrayList<Book> searchByTitle(String title) {
        ArrayList<Book> results = new ArrayList<>();
        String search = title.toLowerCase();

        for (Book b : mainList) {
            if (b.getTitle().toLowerCase().contains(search)) {
                results.add(b);
            }
        }

        return results;
    }

    // helper method
    public int getMainInventoryCount() {
        return mainList.size();
    }
}