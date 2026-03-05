package Repository;

import model.AvailableBooks;
import model.Book;

import java.util.*;

public class BookRepo {
    private ArrayList<Book> books = new ArrayList<>();
    private AvailabeBooksRepo availabeBooks;

    public BookRepo(AvailabeBooksRepo availabeBooks) {
        this.availabeBooks = availabeBooks; // use the same instance from BookService
    }

    public void addBook(Book book) {
        book.setBookId("B" + (books.size() + 1));
        books.add(book);
        for (int i = 1; i <= book.getTotCopies(); i++) {
            String id = book.getBookId() + "-C" + i;
            availabeBooks.addAvailableBooks(new AvailableBooks(book.getBookId(), id));
        }
    }

    public void changeInCopies(String bookId, int val) {
        for (Book b : books) {
            if (bookId.equalsIgnoreCase(b.getBookId())) {
                b.setAvailaCopies(b.getAvailaCopies() + val);
                return;
            }
        }

    }

    public String isBookAvailable(String title) {

        Book bk = null;
        for (Book b : books) {
            if (title.equalsIgnoreCase(b.getTitle()) && b.getAvailaCopies() > 0) {
                bk = b;
                break;
            }
        }
        if (bk == null)
            return null;
        return bk.getBookId();
    }

    public Book getBookdetails(String bookId) { // one Book
        for (Book b : books) {
            if (bookId.equalsIgnoreCase(b.getBookId())) {
                return b;
            }
        }
        return null;
    }

    public ArrayList<Book> getBooksKeyword(String keyword) {
        keyword = keyword.toLowerCase();
        ArrayList<Book> booksByKey = new ArrayList<>();
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(keyword) || b.getAuthor().toLowerCase().contains(keyword)) {
                booksByKey.add(b);
            }
        }
        return booksByKey;
    }

}
