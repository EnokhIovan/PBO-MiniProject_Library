package Percobaan3;

public class Main {
  public static void main(String[] args) {
    Library library = new Library();
    Admin admin = new Admin(1, "Budi", library);

    // TEST CASE 1: tambah buku
    admin.addBook("Pemrograman Java", "Andi");
    admin.addBook("Struktur Data", "Dewi");
//    library.displayBooks();

    // TEST CASE 2: tambah member
    admin.addMember("Rehan", "08123456789");
    admin.addMember("Rusdi", "08987654321");
//    library.displayMembers();

    // TEST CASE 3: peminjaman
//    admin.addLoan(2, 2);
//    admin.addLoan(2, 1);   // ditolak: buku sedang dipinjam
//    admin.addLoan(9, 1);   // ditolak: buku tidak ada
//    admin.addLoan(1, 9);   // ditolak: member tidak ada
//    library.displayLoans();
//    library.displayBooks();

    // TEST CASE 4: pengembalian
//    admin.returnBook(2);
//    admin.returnBook(2);   // ditolak: tidak sedang dipinjam
//    admin.returnBook(9);   // ditolak: buku tidak ada
//    library.displayLoans();
//    library.displayBooks();
  }
}