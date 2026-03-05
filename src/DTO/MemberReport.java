package DTO;

import java.time.LocalDate;

public class MemberReport {
    private String bookId;
    private String copyId;
    private String bookName;
    private LocalDate buyDate;
    private LocalDate dueDate;

    public MemberReport(String bookId, String copyId ,String bookName, LocalDate buyDate, LocalDate dueDate) {
        this.bookId = bookId;
        this.copyId = copyId;
        this.bookName = bookName;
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

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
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
