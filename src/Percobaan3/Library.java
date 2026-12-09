package Percobaan3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Library {
  private ArrayList<Book> books;
  private ArrayList<Member> members;
  private ArrayList<Loan> loans;
  private FinePolicy finePolicy;

  public Library(FinePolicy finePolicy) {
    this.books = new ArrayList<>();
    this.members = new ArrayList<>();
    this.loans = new ArrayList<>();
    this.finePolicy = finePolicy;
  }

  public FinePolicy getFinePolicy() {
    return finePolicy;
  }

  // List yang dikembalikan read-only, supaya data tidak bisa
  // ditambah/dihapus dari luar tanpa lewat Admin
  public List<Book> getBooks() {
    return Collections.unmodifiableList(books);
  }

  public List<Member> getMembers() {
    return Collections.unmodifiableList(members);
  }

  public List<Loan> getLoans() {
    return Collections.unmodifiableList(loans);
  }

  // package-private: penyimpanan data, dipanggil oleh Admin
  void saveBook(Book book) {
    books.add(book);
  }

  void saveMember(Member member) {
    members.add(member);
  }

  void saveLoan(Loan loan) {
    loans.add(loan);
  }

  // Pencarian data
  public Book findBookById(int id) {
    for (Book book : books) {
      if (book.getId() == id) {
        return book;
      }
    }
    return null;
  }

  public Member findMemberById(int id) {
    for (Member member : members) {
      if (member.getId() == id) {
        return member;
      }
    }
    return null;
  }

  public Loan findActiveLoanByBookId(int bookId) {
    for (Loan loan : loans) {
      if (loan.getBook().getId() == bookId && !loan.isReturned()) {
        return loan;
      }
    }
    return null;
  }

  // Tampilan daftar
  public void displayBooks() {
    System.out.println("-=-=- Daftar Buku -=-=-");
    if (books.isEmpty()) {
      System.out.println("(belum ada buku)");
    }
    for (Book book : books) {
      book.bookDisplay();
      System.out.println();
    }
    System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-");
  }

  public void displayMembers() {
    System.out.println("-=-=- Daftar Member -=-=-");
    if (members.isEmpty()) {
      System.out.println("(belum ada member)");
    }
    for (Member member : members) {
      member.memberDisplay();
      System.out.println();
    }
    System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-");
  }

  public void displayLoans() {
    System.out.println("-=-=- Daftar Peminjaman -=-=-");
    if (loans.isEmpty()) {
      System.out.println("(belum ada peminjaman)");
    }
    for (Loan loan : loans) {
      loan.displayLoan();
      System.out.println();
    }
    System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-");
  }
}