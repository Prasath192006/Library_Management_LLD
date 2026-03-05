package Repository;

import model.Members;

import java.lang.reflect.Member;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Collectors;

public class MemberRepo {
    private ArrayList<Members> members = new ArrayList<>();

    public void addMember(Members member){
        member.setMemberId("M"+(members.size()+1));
        members.add(member);
    }

    public Members getMemberDetails(String memberId){
        for(Members m: members){
            if(m.getMemberId().equalsIgnoreCase(memberId)){
                return m;
            }
        }
        return null;
    }

    public void incrementPurchaseCount(String memberId){
        for(Members m:members){
            if(memberId.equalsIgnoreCase(m.getMemberId())){
                m.setBookCount(m.getBookCount()+1);
                m.setCurrentBookCount(m.getCurrentBookCount()+1);
                break;
            }
        }
    }

    public void decreaseCurrentBookCount(String memberId){
        for(Members m:members){
            if(memberId.equalsIgnoreCase(m.getMemberId())){
                m.setCurrentBookCount(m.getCurrentBookCount()-1);
                break;
            }
        }
    }

    public ArrayList<Members> getTopBorrowers(){
        ArrayList<Members> list = members.stream()
                .sorted(Comparator.comparingInt(Members::getBookCount).reversed())
                .limit(5)
                .collect(Collectors.toCollection(ArrayList :: new));

        return list;
    }


}
