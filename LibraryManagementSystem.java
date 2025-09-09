import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// Book class
class Book {
    private String title;
    private String author;
    private int quantity;

    public Book(String title, String author, int quantity) {
        this.title = title;
        this.author = author;
        this.quantity = quantity;
    }

    // Getters and setters
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Title: " + title + ", Author: " + author + ", Quantity: " + quantity;
    }
}

// Member class
class Member {
    private String name;
    private String memberId;

    public Member(String name, String memberId) {
        this.name = name;
        this.memberId = memberId;
    }

    // Getters
    public String getMemberId() {
        return memberId;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Member ID: " + memberId;
    }
}

// Transaction class
class Transaction {
    private Book book;
    private Member member;
    private String date;

    public Transaction(Book book, Member member, String date) {
        this.book = book;
        this.member = member;
        this.date = date;
    }

    // Getters
    public Book getBook() {
        return book;
    }

    public Member getMember() {
        return member;
    }

    public String getDate() {
        return date;
    }
}

// Library class
class Library {
    private Map<String, Book> books = new HashMap<>();
    private Map<String, Member> members = new HashMap<>();
    private Scanner scanner;

    public Library(Scanner scanner) {
        this.scanner = scanner;
    }

    // Method to add a book to the library
    public void addBook(Book book) {
        books.put(book.getTitle(), book);
    }

    // Method to add a member to the library
    public void addMember(Member member) {
        members.put(member.getMemberId(), member);
    }

    // Method to display available books
    public void displayAvailableBooks() {
        System.out.println("Available Books:");
        for (Book book : books.values()) {
            if (book.getQuantity() > 0) {
                System.out.println(book);
            }
        }
    }

    // Method to borrow a book
    public void borrowBookPrompt() {
        System.out.println("Borrow a Book");
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();
        System.out.print("Enter member ID: ");
        String memberId = scanner.nextLine();
        System.out.print("Enter date (YYYY-MM-DD): ");
        String date = scanner.nextLine();
        borrowBook(title, memberId, date);
    }

    // Method to return a book
    public void returnBookPrompt() {
        System.out.println("Return a Book");
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();
        System.out.print("Enter member ID: ");
        String memberId = scanner.nextLine();
        returnBook(title, memberId);
    }

    // Method to borrow a book
    public void borrowBook(String title, String memberId, String date) {
        // Display available books
        displayAvailableBooks();

        // Proceed with borrowing
        Book book = books.get(title);
        Member member = members.get(memberId);
        if (book == null || member == null) {
            System.out.println("Book or member not found.");
            return;
        }

        if (book.getQuantity() == 0) {
            System.out.println("Book '" + title + "' is out of stock.");
            return;
        }

        book.setQuantity(book.getQuantity() - 1);
        Transaction transaction = new Transaction(book, member, date);
        System.out.println("Book '" + title + "' borrowed successfully by member " + memberId + ".");
        System.out.println("Transaction details:");
        System.out.println("Book: " + book.getTitle());
        System.out.println("Borrower: " + member.getMemberId());
        System.out.println("Date: " + date);
    }

    // Method to return a book
    public void returnBook(String title, String memberId) {
        Book book = books.get(title);
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        book.setQuantity(book.getQuantity() + 1);
        System.out.println("Book '" + title + "' returned successfully by member " + memberId + ".");
    }

    // Method to search for a book by title
    public Book searchBook(String title) {
        return books.getOrDefault(title, null);
    }

    // Method to search for a member by ID
    public Member searchMember(String memberId) {
        return members.getOrDefault(memberId, null);
    }
}

// Main class for user interaction
public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library(scanner);

        // Adding books and members (can be extended)
        library.addBook(new Book("Java Programming", "John Doe", 5));
        library.addBook(new Book("Data Structures", "Jane Smith", 3));
        library.addBook(new Book("Operating Systems", "Jack Pheonix", 7));
        library.addBook(new Book("Computer Organization and Architecture", "Phil Health", 4));
        library.addBook(new Book("Management for Engineers", "Elizabeth Janes", 5));
        library.addBook(new Book("Internet of Things", "Jane Jamison", 8));
        library.addBook(new Book("IOT Sensors & Devices", "Batak Jones", 9));
        library.addMember(new Member("Darshil", "1001"));
        library.addMember(new Member("Kaivalya", "1002"));
        library.addMember(new Member("Kunj", "1003"));
        library.addMember(new Member("Vivek", "1004"));

        // Command-line interface loop
        while (true) {
            System.out.println("Welcome to the Library Management System!");
            System.out.println("1. Borrow a Book");
            System.out.println("2. Return a Book");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    library.borrowBookPrompt();
                    break;
                case 2:
                    library.returnBookPrompt();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
