package com.library;

import java.util.HashMap;
import java.util.Map;

public class Library {
    private Map<String, Book> books = new HashMap<>();
    private Map<String, Member> members = new HashMap<>();

    public void addBook(Book book) {
        books.put(book.getTitle(), book);
    }

    public void addMember(Member member) {
        members.put(member.getMemberId(), member);
    }

    public void borrowBook(String title, String memberId, String date) {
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

    public void returnBook(String title, String memberId) {
        Book book = books.get(title);
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }
        book.setQuantity(book.getQuantity() + 1);
        System.out.println("Book '" + title + "' returned successfully by member " + memberId + ".");
    }

    public Book searchBook(String title) {
        return books.getOrDefault(title, null);
    }

    public Member searchMember(String memberId) {
        return members.getOrDefault(memberId, null);
    }

    public void displayAvailableBooks() {
        System.out.println("Available Books:");
        for (Book book : books.values()) {
            if (book.getQuantity() > 0) {
                System.out.println(book);
            }
        }
    }
}