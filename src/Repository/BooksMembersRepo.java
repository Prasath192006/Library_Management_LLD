package Repository;

import DTO.BookReport;
import DTO.MemberReport;
import model.Book;
import model.BookMembers;
import model.Members;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class BooksMembersRepo {
    private BookRepo bookRepo;
    private MemberRepo memberRepo;
    private final ArrayList<BookMembers> bookMembers = new ArrayList<>();

    public BooksMembersRepo(BookRepo bookRepo, MemberRepo memberRepo) {
        this.bookRepo = bookRepo;
        this.memberRepo = memberRepo;
    }

    public void addToBookMembers(BookMembers bm) {
        bookMembers.add(bm);
    }

    public BookMembers getBookMemberDetails(String bookId, String memberId, String copyId) {
        for (BookMembers bm : bookMembers) {
            if (bookId.equalsIgnoreCase(bm.getBookId()) && memberId.equalsIgnoreCase(bm.getMemberId())
                    && copyId.equalsIgnoreCase(bm.getCopyId())) {
                return bm;
            }
        }
        return null;
    }

    public void removeBookMemberRecord(String bookId, String memberId, String copyId) {
        bookMembers.removeIf(bm -> bookId.equalsIgnoreCase(bm.getBookId()) &&
                memberId.equalsIgnoreCase(bm.getMemberId()) &&
                copyId.equalsIgnoreCase(bm.getCopyId()));
    }

    public ArrayList<MemberReport> getMemberReport(String memberId) {
        ArrayList<MemberReport> memberReports = new ArrayList<>();
        for (BookMembers bm : bookMembers) {
            if (bm.getMemberId().equals(memberId)) {
                Book b = bookRepo.getBookdetails(bm.getBookId());
                memberReports.add(new MemberReport(bm.getBookId(), bm.getCopyId(), b.getTitle(), bm.getBuyDate(),
                        bm.getDueDate()));
            }
        }
        return memberReports;
    }

    public ArrayList<BookReport> getBookMemReport(String bookId) {
        ArrayList<BookReport> report = new ArrayList<>();
        for (BookMembers bm : bookMembers) {
            if (bm.getBookId().equalsIgnoreCase(bookId)) {
                Members member = memberRepo.getMemberDetails(bm.getMemberId());
                report.add(new BookReport(bm.getMemberId(), member.getName(), bm.getCopyId(), bm.getBuyDate(),
                        bm.getDueDate()));
            }
        }

        return report;
    }

}
