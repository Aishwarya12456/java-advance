import java.util.*;

public class LibraryBookManagement {

    public static void main(String[] args) {
        ArrayList<String> availableBooks = new ArrayList<>();

        availableBooks.add("Java Programming");
        availableBooks.add("Python Basics");
        availableBooks.add("Data Structures");
        availableBooks.add("Operating Systems");
        HashMap<Integer, String> issuedBooks = new HashMap<>();
        issueBook(availableBooks, issuedBooks, 101, "Java Programming", "Aishu");
        issueBook(availableBooks, issuedBooks, 102, "Python Basics", "Rahul");
        System.out.println("Available Books:");
        System.out.println(availableBooks);

        System.out.println("\nIssued Books:");
        displayIssuedBooks(issuedBooks);
        returnBook(availableBooks, issuedBooks, 101, "Java Programming");
        System.out.println("\nAfter returning book:");
        System.out.println("Available Books:");
        System.out.println(availableBooks);

        System.out.println("\nIssued Books:");
        displayIssuedBooks(issuedBooks);
    }
    static void issueBook(ArrayList<String> available,
                          HashMap<Integer, String> issued,
                          int bookId, String bookName, String student) {

        if (available.contains(bookName)) {
            available.remove(bookName);
            issued.put(bookId, student);
            System.out.println("Book issued: " + bookName + " to " + student);
        } else {
            System.out.println("Book not available: " + bookName);
        }
    }
    static void returnBook(ArrayList<String> available,
                           HashMap<Integer, String> issued,
                           int bookId, String bookName) {

        if (issued.containsKey(bookId)) {
            issued.remove(bookId);
            available.add(bookName);
            System.out.println("Book returned: " + bookName);
        }
    }
    static void displayIssuedBooks(HashMap<Integer, String> issued) {

        for (Map.Entry<Integer, String> entry : issued.entrySet()) {
            System.out.println("Book ID: " + entry.getKey() +
                    " Issued To: " + entry.getValue());
        }
    }
}
