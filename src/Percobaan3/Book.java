package Percobaan3;

public class Book {
  private int id;
  private String title;
  private String author;
  private boolean isAvailable;

  // package-private: hanya bisa dibuat lewat Admin.addBook()
  Book(int id, String title, String author) {
    this.id = id;
    this.title = title;
    this.author = author;
    this.isAvailable = true;
  }

  public int getId() {
    return id;
  }

  public String getTitle() {
    return title;
  }

  public String getAuthor() {
    return author;
  }

  public boolean isAvailable() {
    return isAvailable;
  }

  // package-private: status buku hanya berubah lewat proses peminjaman (Loan)
  void markBorrowed() {
    this.isAvailable = false;
  }

  void markReturned() {
    this.isAvailable = true;
  }

  public void bookDisplay() {
    System.out.println("ID        : " + id);
    System.out.println("Judul     : " + title);
    System.out.println("Penulis   : " + author);
    System.out.println("Tersedia  : " + (isAvailable ? "Ya" : "Tidak"));
  }
}