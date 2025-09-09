package com.library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();

        // Sample data from your project[1][2]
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

        boolean running = true;
        while (running) {
            System.out.println("\nLibrary Management System");
            System.out.println("1. Display Available Books");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Search Book");
            System.out.println("5. Search Member");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    library.displayAvailableBooks();
                    break;
                case 2:
                    System.out.print("Enter book title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter member ID: ");
                    String memberId = scanner.nextLine();
                    System.out.print("Enter date (YYYY-MM-DD): ");
                    String date = scanner.nextLine();
                    library.borrowBook(title, memberId, date);
                    break;
                case 3:
                    System.out.print("Enter book title: ");
                    title = scanner.nextLine();
                    System.out.print("Enter member ID: ");
                    memberId = scanner.nextLine();
                    library.returnBook(title, memberId);
                    break;
                case 4:
                    System.out.print("Enter book title: ");
                    title = scanner.nextLine();
                    Book book = library.searchBook(title);
                    System.out.println(book != null ? book : "Book not found.");
                    break;
                case 5:
                    System.out.print("Enter member ID: ");
                    memberId = scanner.nextLine();
                    Member member = library.searchMember(memberId);
                    System.out.println(member != null ? member : "Member not found.");
                    break;
                case 6:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }
}
