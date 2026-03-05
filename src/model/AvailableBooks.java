package model;

public class AvailableBooks {
    private String bookId;
    private String copyId;

    public AvailableBooks(String bookId, String copyId) {
        this.bookId = bookId;
        this.copyId = copyId;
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
}
