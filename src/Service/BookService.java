package Service;

import DTO.BookReport;
import DTO.MemberReport;
import Repository.AvailabeBooksRepo;
import Repository.BookRepo;
import Repository.BooksMembersRepo;
import Repository.MemberRepo;
import model.AvailableBooks;
import model.Book;
import model.BookMembers;
import model.Members;

import java.lang.reflect.Array;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class BookService {
    public BookRepo bookRepo;
    public AvailabeBooksRepo availabeBooksRepo;
    public BooksMembersRepo booksMembersRepo;
    public MemberRepo memberRepo;
    public MemberService memberService;

    public BookService(AvailabeBooksRepo availabeBooksRepo,
            BookRepo bookRepo,
            MemberRepo memberRepo,
            BooksMembersRepo booksMembersRepo,
            MemberService memberService) {
        this.availabeBooksRepo = availabeBooksRepo;
        this.bookRepo = bookRepo;
        this.memberRepo = memberRepo;
        this.booksMembersRepo = booksMembersRepo;
        this.memberService = memberService;
    }

    // ADD BOOK --------------------
    public void addBook(Book book) {
        bookRepo.addBook(book);
    }

    // PURCHASE BOOK--------------
    public String purchaseBook(String memberId, String title) {

        Members member = memberRepo.getMemberDetails(memberId);
        if (member == null) {
            return "Member not found.";
        }
        if (member.getCurrentBookCount() >= 3) {
            return "Borrow limit reached. Cannot borrow more than 3 books.";
        }

        String bookId = bookRepo.isBookAvailable(title);
        if (bookId == null) {
            return "Book Not Available";
        }

        String copyId = availabeBooksRepo.getCopyId(bookId);
        bookRepo.changeInCopies(bookId, -1);
        LocalDate today = LocalDate.now();
        LocalDate dateAfter14Days = today.plusDays(14);

        booksMembersRepo.addToBookMembers(new BookMembers(bookId,
                memberId,
                copyId,
                today,
                dateAfter14Days));
        memberRepo.incrementPurchaseCount(memberId);

        return ("Book Purchased Successfully\nBookID:" + bookId + " CopyId:" + copyId);
    }

    // RETURN BOOK----------------------
    public void returnBook(String memberId, String copyId, String bookId) {

        Members member = memberRepo.getMemberDetails(memberId);
        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        Book book = bookRepo.getBookdetails(bookId);
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        BookMembers bm = booksMembersRepo.getBookMemberDetails(bookId, memberId, copyId);
        if (bm == null) {
            System.out.println("No borrow record found for this member and book.");
            return;
        }

        booksMembersRepo.removeBookMemberRecord(bookId, memberId, copyId);
        bookRepo.changeInCopies(bookId, 1);
        availabeBooksRepo.addAvailableBooks(new AvailableBooks(bookId, copyId));
        memberRepo.decreaseCurrentBookCount(memberId); // reduce active count

        LocalDate today = LocalDate.now();
        long overdueDays = ChronoUnit.DAYS.between(bm.getDueDate(), today);
        if (overdueDays > 0) {
            long fine = overdueDays * 2;
            System.out.println("Overdue by " + overdueDays + " day(s). Fine: Rs." + fine);
        } else {
            System.out.println("Returned on time. No fine.");
        }

        System.out.println("Book Returned Successfully!");
    }

    // Search Book
    public void searchBook(String keyword) {
        ArrayList<Book> booksByKey = bookRepo.getBooksKeyword(keyword);
        if (booksByKey.isEmpty()) {
            System.out.println("Invalid Title/Author Name!!!!! \n Try Again");
            return;
        } else {
            System.out.println("BookID\tTitle\tAuthor\tAvailableCopies");
            for (Book b : booksByKey) {
                System.out.println(
                        b.getBookId() + "\t" + b.getTitle() + "\t" + b.getAuthor() + "\t" + b.getAvailaCopies());
            }
        }
    }

    // Book Report
    public void bookReport(String bookId) {
        Book bk = bookRepo.getBookdetails(bookId);
        if (bk == null) {
            System.out.println("Invalid BookId!!! \nTry Again");
            return;
        }
        System.out.println("Book ID:" + bookId + "\n" + "Book Name" + bk.getTitle() + "\n" + "Available Copies"
                + bk.getAvailaCopies());
        if (bk.getAvailaCopies() == bk.getTotCopies()) {
            System.out.println("Book is not Purchased by Anyone...");
        } else {
            ArrayList<BookReport> reports = booksMembersRepo.getBookMemReport(bookId);
            System.out.println("Member Details:");
            System.out
                    .println("MemberID" + "\t" + "MemberID" + "\t" + "CopyID" + "\t" + "BorrowDate" + "\t" + "DueDate");
            for (BookReport r : reports) {
                System.out.println(r.getMemberId() + "\t" + r.getMemberName() + "\t" + r.getCopyId() + "\t"
                        + r.getBuyDate() + "\t" + r.getDueDate());
            }
        }
    }

}
