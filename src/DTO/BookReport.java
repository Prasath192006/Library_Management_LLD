package DTO;

import java.time.LocalDate;

public class BookReport {
    private String memberId;
    private String memberName;
    private String copyId;
    private LocalDate buyDate;
    private LocalDate dueDate;

    public BookReport(String memberId, String memberName, String copyId, LocalDate buyDate, LocalDate dueDate) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.copyId = copyId;
        this.buyDate = buyDate;
        this.dueDate = dueDate;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public String getCopyId() {
        return copyId;
    }

    public void setCopyId(String copyId) {
        this.copyId = copyId;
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
