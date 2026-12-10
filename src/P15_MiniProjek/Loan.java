package P15_MiniProjek;

import java.time.LocalDate;

public class Loan {
  static final int LOAN_DURATION_DAYS = 7;

  private int id;
  private Book book;
  private Admin admin;
  private Member member;
  private LocalDate borrowDate;
  private LocalDate dueDate;
  private LocalDate returnDate;
  private boolean isReturned;
  private int fine;

  Loan(int id, Book book, Admin admin, Member member, LocalDate borrowDate) {
    this.id = id;
    this.book = book;
    this.admin = admin;
    this.member = member;
    this.borrowDate = borrowDate;
    this.dueDate = borrowDate.plusDays(LOAN_DURATION_DAYS);
    this.returnDate = null;
    this.isReturned = false;
    this.fine = 0;
    this.book.markBorrowed();
  }

  // Menerima custom date
  void returnBook(FinePolicy finePolicy) {
    returnBook(finePolicy, LocalDate.now());
  }
  // Tidak menerima custom date
  void returnBook(FinePolicy finePolicy, LocalDate returnDate) {
    if (isReturned) {return;}

    this.isReturned = true;
    this.returnDate = returnDate;
    this.fine = finePolicy.calculateFine(dueDate, returnDate);
    this.book.markReturned();
  }
  public Book getBook() {
    return book;
  }
  public Member getMember() {
    return member;
  }
  public int getFine() {
    return fine;
  }
  public boolean isReturned() {
    return isReturned;
  }

  public void displayLoan() {
    System.out.println("ID Pinjam     : " + id);
    System.out.println("Buku          : " + book.getTitle() + " (ID " + book.getId() + ")");
    System.out.println("Admin         : " + admin.getName() + " (ID " + admin.getId() + ")");
    System.out.println("Member        : " + member.getName() + " (ID " + member.getId() + ")");
    System.out.println("Tgl Pinjam    : " + borrowDate);
    System.out.println("Jatuh Tempo   : " + dueDate);
    System.out.println("Tgl Kembali   : " + (returnDate != null ? returnDate : "-"));
    System.out.println("Sudah Kembali : " + (isReturned ? "Ya" : "Belum"));
    System.out.println("Denda         : Rp" + fine);
  }
}
