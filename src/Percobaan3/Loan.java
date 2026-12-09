package Percobaan3;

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

  // package-private: hanya bisa dibuat lewat Admin.addLoan()
  Loan(int id, Book book, Admin admin, Member member) {
    this(id, book, admin, member, LocalDate.now());
  }

  // package-private: versi dengan tanggal pinjam eksplisit (dipakai untuk pengujian)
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

  // package-private: dipicu lewat Admin.returnBook(),
  // logika perubahan datanya tetap milik Loan sendiri
  void returnBook(FinePolicy finePolicy) {
    returnBookOnDate(finePolicy, LocalDate.now());
  }

  void returnBookOnDate(FinePolicy finePolicy, LocalDate returnDate) {
    if (isReturned) {
      return;
    }
    this.isReturned = true;
    this.returnDate = returnDate;
    this.fine = finePolicy.calculateFine(dueDate, returnDate);
    this.book.markReturned();
  }

  public int getId() {
    return id;
  }

  public Book getBook() {
    return book;
  }

  public Admin getAdmin() {
    return admin;
  }

  public Member getMember() {
    return member;
  }

  public LocalDate getBorrowDate() {
    return borrowDate;
  }

  public LocalDate getDueDate() {
    return dueDate;
  }

  public LocalDate getReturnDate() {
    return returnDate;
  }

  public boolean isReturned() {
    return isReturned;
  }

  public int getFine() {
    return fine;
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