package model;

import java.util.*;

public class Book {
    private String bookId;
    private String title;
    private String author;
    private int totCopies;
    private int availaCopies;

    public Book(String title, String author, int Copies) {
        this.title = title;
        this.author = author;
        this.totCopies = Copies;
        this.availaCopies = Copies;
    }

    public String getBookId() {
        return bookId;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getAvailaCopies() {
        return availaCopies;
    }

    public void setAvailaCopies(int availaCopies) {
        this.availaCopies = availaCopies;
    }

    public int getTotCopies() {
        return totCopies;
    }

    public void setTotCopies(int totCopies) {
        this.totCopies = totCopies;
    }
}
