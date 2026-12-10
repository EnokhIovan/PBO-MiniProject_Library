package P15_MiniProjek;

import java.time.LocalDate;
import java.util.List;

public class Main {
  private static void testCase(Library library, Admin admin, LocalDate today){
    // TEST CASE 1: tambah buku
    admin.addBook(
      "Pemrograman Java",
      "Andi");
    admin.addBook(
      "Struktur Data",
      "Dewi");
    library.displayBooks();

    // TEST CASE 2: tambah member
    admin.addMember(
      "Rehan",
      "08123456789");
    admin.addMember(
      "Rusdi",
      "08987654321");
    library.displayMembers();

    // TEST CASE 3: peminjaman
    // Case normal
    admin.addLoan(2, 2);
    // Case buku sedang dipinjam
//    admin.addLoan(2, 1);
    // Case buku tidak ada
//    admin.addLoan(9, 1);
    // Case member tidak ada
//    admin.addLoan(1, 16);
//    library.displayLoans();

    // TEST CASE 4: pengembalian
    // Case normal
    admin.returnBook(2);
    // Case buku tidak sedang dipinjam
//    admin.returnBook(1);
    // Case buku tidak ada
//    admin.returnBook(9);
//    library.displayLoans();
//    library.displayBooks();

    // TEST CASE 5: riwayat peminjaman
//    admin.addLoan(1, 1);
//    admin.addLoan(2, 2);
//    library.displayLoans();
//    library.displayBooks();

    // TEST CASE 6: pembuktian denda
    // (tarif Rp1000/hari, masa pinjam 7 hari)
    // Case tepat di jatuh tempo
//    admin.addLoan(
//      2, 1,
//      today.minusDays(7));
//    admin.returnBook(2);

    // Case terlambat 3 hari
//    admin.addLoan(
//      1, 2,
//      today.minusDays(10));
//    admin.returnBook(1);

    // Case terlambat 10 hari
//    admin.addLoan(
//      1, 1,
//      today.minusDays(17));
//    admin.returnBook(1);

//    library.displayLoans();

    // TEST CASE 7: tarif denda berbeda pada perpustakaan lain
//    title("TEST CASE 7: Tarif denda berbeda (Rp2000/hari)");
//    Library library2 = new Library(new DailyFinePolicy(2000));
//    Admin admin2 = new Admin(2, "Sari", library2);
//    admin2.addBook("Pemrograman Java", "Andi");
//    admin2.addMember("Rehan", "08123456789");

//    caseLabel("Case terlambat 3 hari dengan tarif Rp2000 (diharapkan: Rp6000)");
//    admin2.addLoan(1, 1, today.minusDays(10));
//    admin2.returnBook(1);
//    System.out.println();
//    library2.displayLoans();
  }

  private static void skenario(Library library, Admin admin, LocalDate today){
    Book book = admin.addBook("Sejarah Kelam Kekaisaran Rongawi Kuno", "Bagas");
    Member member = admin.addMember("Suprapto", "081543216789");
    // CASE 2: INPUT INVALID
//    admin.addLoan(991, member.getId());
//    admin.addLoan(1, 9);

    // CASE 3: BOUNDARY DOMAIN
//    admin.addLoan(1, 1, today.minusDays(7));
//    admin.returnBook(1);
//    library.displayLoans();

    // CASE 4: UBAH IMPLEMENTSAI INTERFACE (Tidak ada denda)
//    FinePolicy newPolicy = (dueDate, returnDate) -> 0;
//    Library newLibrary = new Library(newPolicy);
//    Admin newAdmin = new Admin(2, "Admin 2", newLibrary);
//
//    Book b1 = newAdmin.addBook("Design Patterns", "GoF");
//    Member m1 = newAdmin.addMember("Budi", "08123456789");
//
//    newAdmin.addLoan(b1.getId(), m1.getId(), LocalDate.now().minusDays(9));
//    Loan loanFlat = newLibrary.findActiveLoanByBookId(b1.getId());
//    newAdmin.returnBook(b1.getId());
//    newLibrary.displayLoans();
//    System.out.println("Denda dengan policy baru (Flat): " + loanFlat.getFine());

    // CASE 5: KEAMANAN ELEMEN
//    List<Book> daftarBuku = library.getBooks();
//    daftarBuku.add(
//      new Book(10, "Sejarah Paliwaran", "Elwara"));

    // CASE 6: KEAMANAN STATE INTERNAL
    book.isAvailable = false;
  }

  public static void main(String[] args) {
    Library library = new Library(new DailyFinePolicy(1000));
    Admin admin = new Admin(1, "Budi", library);
    LocalDate today = LocalDate.now();

//    testCase(library, admin, today);
    skenario(library, admin, today);

  }
}