public class IssueRecord {
    private int recordId;
    private int bookId;
    private int memberId;
    private String status;

    public IssueRecord(int recordId, int bookId, int memberId) {
        this.recordId = recordId;
        this.bookId = bookId;
        this.memberId = memberId;
        this.status = "Active";
    }

    public int getRecordId() {
        return recordId;
    }

    public int getBookId() {
        return bookId;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}