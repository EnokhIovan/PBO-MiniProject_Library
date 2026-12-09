package P15_MiniProjek;

import java.time.LocalDate;

public class Main {
  public static void main(String[] args) {
    Library library = new Library(new DailyFinePolicy(1000));
    Admin admin = new Admin(1, "Budi", library);
    LocalDate today = LocalDate.now();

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
}