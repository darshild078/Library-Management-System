package com.library;

public class Transaction {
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

    @Override
    public String toString() {
        return "Transaction: Book=" + book.getTitle() + ", Member=" + member.getMemberId() + ", Date=" + date;
    }
}