package Percobaan3;

import java.time.LocalDate;

public class Loan {
  private int id;
  private Book book;
  private Admin admin;
  private Member member;
  private LocalDate borrowDate;
  private LocalDate returnDate;
  private boolean isReturned;

  // package-private: hanya bisa dibuat lewat Admin.addLoan()
  Loan(int id, Book book, Admin admin, Member member) {
    this.id = id;
    this.book = book;
    this.admin = admin;
    this.member = member;
    this.borrowDate = LocalDate.now();
    this.returnDate = null;
    this.isReturned = false;
    this.book.markBorrowed();
  }

  // package-private: hanya dipicu lewat Admin.returnBook(),
  // tapi logika perubahan datanya tetap milik Loan sendiri
  void returnBook() {
    if (isReturned) {
      return;
    }
    this.isReturned = true;
    this.returnDate = LocalDate.now();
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

  public LocalDate getReturnDate() {
    return returnDate;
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
    System.out.println("Tgl Kembali   : " + (returnDate != null ? returnDate : "-"));
    System.out.println("Sudah Kembali : " + (isReturned ? "Ya" : "Belum"));
  }
}