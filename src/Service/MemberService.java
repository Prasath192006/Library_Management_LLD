package Service;

import DTO.MemberReport;
import Repository.BooksMembersRepo;
import Repository.MemberRepo;
import model.Members;

import java.util.ArrayList;

public class MemberService {

        private MemberRepo memberRepo;
        private BooksMembersRepo booksMembersRepo;

        public MemberService(MemberRepo memberRepo, BooksMembersRepo booksMembersRepo) {
            this.memberRepo = memberRepo;
            this.booksMembersRepo = booksMembersRepo;
        }


    public void addMember(Members member){
        memberRepo.addMember(member);
    }

    //Member Report BY ID

    public void memberReport(String memberID){
        Members member = memberRepo.getMemberDetails(memberID);
        if(member == null){
            System.out.println("Invalid MemberID!!! \n Try Again.....");
            return ;
        }
        ArrayList<MemberReport> reports =  booksMembersRepo.getMemberReport(memberID);
        if(reports.isEmpty()){
            System.out.println("Invalid MemberID!!! \n Try Again.....");
        }
        else {
            System.out.println("Member ID:" + memberID + "\nMember Name:" + member.getName());
            System.out.println("BookId\tBookName\tCopyId\tBorrowDate\tDueDate");
            for (MemberReport r : reports) {
                System.out.println(r.getBookId() + "\t" + r.getBookName() + "\t" + r.getCopyId() + "\t" + r.getBuyDate() + "\t" + r.getDueDate());
            }
        }
    }

    public void topBorrowers(){
        ArrayList<Members> members = memberRepo.getTopBorrowers();
        System.out.println("Top 5 Buyers");
        System.out.println("MemberID\tMemberName\tBookCount");
        for (Members mem:members){
            System.out.println(mem.getMemberId()+"\t"+mem.getName()+"\t"+mem.getBookCount());
        }
    }

}
