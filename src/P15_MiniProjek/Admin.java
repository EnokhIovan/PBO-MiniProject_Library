package P15_MiniProjek;

import java.time.LocalDate;

public class Admin implements User {
  private int id;
  private String name;
  private Library library;

  public Admin(int id, String name, Library library) {
    this.id = id;
    this.name = name;
    this.library = library;
  }

  @Override
  public int getId() {
    return id;
  }
  @Override
  public String getName() {
    return name;
  }

  public Book addBook(String title, String author) {
    int bookId = library.getBooks().size() + 1;
    Book book = new Book(bookId, title, author);
    library.saveBook(book);
    return book;
  }

  public Member addMember(String name, String phoneNumber) {
    int memberId = library.getMembers().size() + 1;
    Member member = new Member(memberId, name, phoneNumber);
    library.saveMember(member);
    return member;
  }

  // Tidak menerima custom date
  public void addLoan(int bookId, int memberId) {
    addLoan(bookId, memberId, LocalDate.now());
  }
  // Menerima custom date
  public void addLoan(int bookId, int memberId, LocalDate borrowDate) {
    Book book = library.findBookById(bookId);
    if (book == null) {
      System.out.println("Buku dengan ID " + bookId + " tidak ditemukan.");
      return;
    }

    Member member = library.findMemberById(memberId);
    if (member == null) {
      System.out.println("Member dengan ID " + memberId + " tidak ditemukan.");
      return;
    }

    if (!book.isAvailable()) {
      System.out.println("Buku '" + book.getTitle() + "' sedang dipinjam.");
      return;
    }

    int loanId = library.getLoans().size() + 1;
    Loan loan = new Loan(loanId, book, this, member, borrowDate);
    library.saveLoan(loan);

    System.out.println("Buku '" + book.getTitle() + "' berhasil dipinjam oleh "
      + member.getName() + ".");
  }

  public void returnBook(int bookId) {
    Book book = library.findBookById(bookId);
    if (book == null) {
      System.out.println("Buku dengan ID " + bookId + " tidak ditemukan.");
      return;
    }

    Loan loan = library.findActiveLoanByBookId(bookId);
    if (loan == null) {
      System.out.println("Buku '" + book.getTitle() + "' tidak sedang dipinjam.");
      return;
    }

    loan.returnBook(library.getFinePolicy());
    String message = "Buku '" + book.getTitle() + "' berhasil dikembalikan oleh "
      + loan.getMember().getName() + ".";
    if (loan.getFine() > 0) {
      message += " Denda keterlambatan: Rp" + loan.getFine();
    }
    System.out.println(message);
  }
}