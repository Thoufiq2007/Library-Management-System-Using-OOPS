import java.util.*;

public class Library extends LibraryOperations {
    private ArrayList<Book> bookList = new ArrayList<>();
    private ArrayList<LibraryMember> memberList = new ArrayList<>();
    private HashMap<Integer, Book> books = new HashMap<>();
    private LinkedHashMap<Integer, IssueRecord> issueRecords = new LinkedHashMap<>();
    private HashSet<Integer> issuedBookIds = new HashSet<>();

    private int nextMemberId = 1001;
    private int nextRecordId = 1;

    @Override
    public void addBook(Book book) {
        if (books.containsKey(book.getBookId())) {
            System.out.println("Book ID already exists!");
            return;
        }

        bookList.add(book);
        books.put(book.getBookId(), book);
        System.out.println("Book Added Successfully!");
    }

    @Override
    public void displayBooks() {
        if (bookList.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        System.out.println("\nBook ID | Name | Author | Category | Copies");
        for (Book book : bookList) {
            book.displayBook();
        }

        System.out.println("Total Books Registered: " + bookList.size());

        System.out.println("\nBooks with Zero Available Copies:");
        boolean found = false;

        for (Book book : bookList) {
            if (book.getAvailableCopies() == 0) {
                book.displayBook();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books are currently unavailable.");
        }
    }

    public void searchBook(int bookId) {
        Book book = books.get(bookId);

        if (book != null) {
            book.displayBook();
        } else {
            System.out.println("Book not found.");
        }
    }

    public void registerStudent(String name, String contact, String department, int year) {
        Student student = new Student(nextMemberId++, name, contact, department, year);
        memberList.add(student);
        System.out.println("Student Registered Successfully!");
        System.out.println("Member ID: " + student.getMemberId());
    }

    public void registerFaculty(String name, String contact, String department, String designation) {
        Faculty faculty = new Faculty(nextMemberId++, name, contact, department, designation);
        memberList.add(faculty);
        System.out.println("Faculty Registered Successfully!");
        System.out.println("Member ID: " + faculty.getMemberId());
    }

    public void displayMembers() {
        if (memberList.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }

        for (LibraryMember member : memberList) {
            member.displayMemberDetails();
        }
    }

    public LibraryMember searchMember(int memberId) {
        for (LibraryMember member : memberList) {
            if (member.getMemberId() == memberId) {
                return member;
            }
        }
        return null;
    }

    @Override
    public void issueBook(int bookId, int memberId) {
        LibraryMember member = searchMember(memberId);
        Book book = books.get(bookId);

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (book.getAvailableCopies() <= 0) {
            System.out.println("No copies available.");
            return;
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);

        IssueRecord record = new IssueRecord(nextRecordId++, bookId, memberId);
        issueRecords.put(record.getRecordId(), record);
        issuedBookIds.add(bookId);

        System.out.println("\nBook Issued Successfully!");
        System.out.println("Member: " + member.getMemberName());
        System.out.println("Book: " + book.getBookName());
        System.out.println("Available Copies: " + book.getAvailableCopies());
    }

    @Override
    public void returnBook(int bookId, int memberId) {
        Book book = books.get(bookId);

        if (book == null || searchMember(memberId) == null) {
            System.out.println("Book or member not found.");
            return;
        }

        IssueRecord activeRecord = null;

        for (IssueRecord record : issueRecords.values()) {
            if (record.getBookId() == bookId
                    && record.getMemberId() == memberId
                    && record.getStatus().equals("Active")) {
                activeRecord = record;
                break;
            }
        }

        if (activeRecord == null) {
            System.out.println("No active issue record found for this member and book.");
            return;
        }

        activeRecord.setStatus("Returned");
        book.setAvailableCopies(book.getAvailableCopies() + 1);

        boolean stillIssued = false;

        for (IssueRecord record : issueRecords.values()) {
            if (record.getBookId() == bookId && record.getStatus().equals("Active")) {
                stillIssued = true;
                break;
            }
        }

        if (!stillIssued) {
            issuedBookIds.remove(bookId);
        }

        System.out.println("Book Returned Successfully!");
        System.out.println("Book: " + book.getBookName());
        System.out.println("Available Copies: " + book.getAvailableCopies());
    }

    public void displayIssuedBooks(boolean activeOnly) {
        boolean found = false;

        for (IssueRecord record : issueRecords.values()) {
            if (activeOnly && !record.getStatus().equals("Active")) {
                continue;
            }

            Book book = books.get(record.getBookId());
            LibraryMember member = searchMember(record.getMemberId());

            System.out.println("Member ID: " + record.getMemberId());
            System.out.println("Member Name: " + (member != null ? member.getMemberName() : "Unknown"));
            System.out.println("Book ID: " + record.getBookId());
            System.out.println("Book Name: " + (book != null ? book.getBookName() : "Unknown"));
            System.out.println("Status: " + record.getStatus());
            System.out.println("--------------------------");
            found = true;
        }

        if (!found) {
            System.out.println("No issue records found.");
        }
    }

    public void generateReport() {
        int totalCopies = 0;
        int activeIssues = 0;

        for (Book book : bookList) {
            totalCopies += book.getAvailableCopies();
        }

        for (IssueRecord record : issueRecords.values()) {
            if (record.getStatus().equals("Active")) {
                activeIssues++;
            }
        }

        System.out.println("\n===== Library Statistics =====");
        System.out.println("Total Books Registered: " + bookList.size());
        System.out.println("Total Members: " + memberList.size());
        System.out.println("Total Active Issues: " + activeIssues);
        System.out.println("Total Available Copies: " + totalCopies);
        System.out.println("Book IDs Currently Issued: " + issuedBookIds);

        System.out.println("\nBooks with Zero Available Copies:");
        boolean found = false;

        for (Book book : bookList) {
            if (book.getAvailableCopies() == 0) {
                book.displayBook();
                found = true;
            }
        }

        if (!found) {
            System.out.println("None.");
        }
    }
}