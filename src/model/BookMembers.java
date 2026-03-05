package model;

import java.util.*;
import java.time.LocalDate;

public class BookMembers {
    private String bookId;
    private String memberId;
    private String copyId;
    private LocalDate buyDate;
    private LocalDate dueDate;

    public BookMembers(String bookId, String memberId, String copyId, LocalDate buyDate, LocalDate dueDate) {
        this.bookId = bookId;
        this.memberId = memberId;
        this.copyId = copyId;
        this.buyDate = buyDate;
        this.dueDate = dueDate;
    }

    public String getBookId() {
        return bookId;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public String getCopyId() {
        return copyId;
    }

    public void setCopyId(String copyId) {
        this.copyId = copyId;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public LocalDate getBuyDate() {
        return buyDate;
    }

    public void setBuyDate(LocalDate buyDate) {
        this.buyDate = buyDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}
