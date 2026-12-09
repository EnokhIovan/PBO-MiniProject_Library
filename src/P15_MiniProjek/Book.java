package P15_MiniProjek;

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
  public boolean isAvailable() {
    return isAvailable;
  }
  void markBorrowed() {
    this.isAvailable = false;
  }
  void markReturned() {
    this.isAvailable = true;
  }
  public void bookDisplay() {
    System.out.printf(
      "ID\t\t : %d%nJudul\t : %s%nPenulis\t : %s%nTersedia : %s%n",
      id, title, author, (isAvailable ? "Ya" : "Tidak"));
  }
}