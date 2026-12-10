# Sistem Manajemen Perpustakaan (PBO15)

Proyek berbasis Java untuk memodelkan dan mengelola operasional dasar perpustakaan, mencakup manajemen koleksi buku, pendaftaran anggota, pencatatan transaksi peminjaman, serta perhitungan denda keterlambatan secara dinamis.

## 1. Requirements (Kebutuhan Sistem)

- **Java Development Kit (JDK):** Versi 11 atau yang lebih baru (mendukung `java.time.LocalDate` dan `java.util.List`).
- **IDE / Text Editor (Opsional):** IntelliJ IDEA (proyek menyertakan konfigurasi `.iml`), Eclipse, NetBeans, atau VS Code.
- **Terminal / Command Prompt:** Untuk kompilasi dan eksekusi menggunakan perintah `javac` dan `java`.

## 2. Cara Menjalankan (How to Run)

### Opsi A: Menggunakan Terminal / Command Prompt

1. Masuk ke direktori source:

   ```powershell
   cd src
   ```

2. Kompilasi seluruh file Java ke folder `out`:

   ```powershell
   javac -d out (Get-ChildItem -Recurse -Filter *.java | ForEach-Object FullName)
   ```

3. Jalankan class utama:

   ```powershell
   java -cp out P15_MiniProjek.Main
   ```

### Opsi B: Menggunakan IntelliJ IDEA

1. Buka aplikasi **IntelliJ IDEA**, lalu pilih **Open** dan arahkan ke folder root `PBO15`.
2. Pastikan **Project SDK** telah terkonfigurasi ke JDK yang terinstal.
3. Buka berkas `src/Percobaan3/Main.java`, kemudian klik tombol **Run** (`Shift + F10`).

## 3. Struktur & Tanggung Jawab Kelas (Class Responsibilities)

Berdasarkan rancangan diagram UML, berikut adalah fungsi dan responsibility masing-masing _class_ serta _interface_ dalam sistem:

- **`Library` (Pusat Data & Penyimpanan):** Bertugas menyimpan seluruh koleksi buku (`books`), daftar anggota (`members`), riwayat peminjaman (`loans`), serta konfigurasi kebijakan denda (`finePolicy`). Kelas ini juga menyediakan fitur pencarian data berdasarkan ID dan menampilkan daftar seluruh data ke layar.
- **`Admin` (Pengelola Operasional / Controller):** Bertindak sebagai aktor utama yang menjalankan alur bisnis perpustakaan, seperti menambahkan buku baru, mendaftarkan anggota, serta memproses transaksi peminjaman dan pengembalian buku ke dalam `Library`.
- **`Member` (Entitas Anggota):** Merepresentasikan data anggota perpustakaan (`id`, `name`, `phoneNumber`) yang dapat melakukan peminjaman buku dan menampilkan informasi profilnya.
- **`Book` (Entitas Buku):** Merepresentasikan data buku (`id`, `title`, `author`) beserta status ketersediaannya (`isAvailable`), serta bertanggung jawab mengubah statusnya menjadi dipinjam (`markBorrowed`) atau tersedia kembali (`markReturned`).
- **`Loan` (Entitas Transaksi Peminjaman):** Mengelola siklus hidup satu transaksi peminjaman yang menghubungkan `Book`, `Member`, dan `Admin`. Kelas ini mengatur tanggal pinjam, tenggat waktu (`LOAN_DURATION_DAYS = 7`), tanggal kembali, status pengembalian, serta memicu perhitungan denda saat buku dikembalikan.
- **`User` (Interface Pengguna):** Mendefinisikan kontrak identitas dasar (`getId()` dan `getName()`) yang wajib dimiliki oleh seluruh entitas pengguna sistem (`Admin` dan `Member`).
- **`FinePolicy` (Interface Kebijakan Denda):** Mendefinisikan kontrak metode perhitungan denda (`calculateFine`) berdasarkan tanggal jatuh tempo dan tanggal pengembalian buku.
- **`DailyFinePolicy` (Implementasi Denda Harian):** Mengimplementasikan `FinePolicy` untuk menghitung total denda secara spesifik berdasarkan jumlah hari keterlambatan dikalikan tarif denda per hari (`finePerDay`).

## 4. Skenario Pengujian (Test Cases)

> **Catatan Tahap Pengembangan (P15 vs P16):**
> Pada tahap **P15** ini, pengujian _test case_ masih dilakukan secara **manual dengan menuliskan pemanggilan metode secara langsung (_hardcode_) di dalam kelas `Main.java`**, sehingga belum berupa program konsol interaktif yang menerima input dari pengguna saat dijalankan. Implementasi dalam bentuk program konsol interaktif akan dikembangkan pada tahap **P16**.

Berikut adalah daftar skenario pengujian fungsional yang dapat diujikan di dalam `Main.java` untuk memvalidasi alur sistem sesuai rancangan kelas:

| No.   | Skenario Pengujian                   | Langkah Pengujian (di `Main.java`)                                                                                                                                    | Hasil yang Diharapkan (Expected Result)                                                                                                          |
| :---- | :----------------------------------- | :-------------------------------------------------------------------------------------------------------------------------------------------------------------------- | :----------------------------------------------------------------------------------------------------------------------------------------------- |
| **1** | Menambahkan Buku Baru                | Memanggil `admin.addBook(title, author)` untuk menambahkan data buku ke objek `Library`.                                                                              | Objek `Book` tersimpan dalam daftar buku `Library` dengan status `isAvailable = true`.                                                           |
| **2** | Mendaftarkan Anggota Baru            | Memanggil `admin.addMember(name, phoneNumber)`.                                                                                                                       | Objek `Member` baru dibuat dan tersimpan dalam daftar anggota `Library`.                                                                         |
| **3** | Peminjaman Buku Tersedia             | Memanggil `admin.addLoan(bookId, memberId)` untuk buku dengan status `isAvailable == true`.                                                                           | Transaksi `Loan` tercatat, `dueDate` diset otomatis 7 hari dari `borrowDate`, dan status buku berubah menjadi tidak tersedia (`markBorrowed()`). |
| **4** | Peminjaman Buku yang Sedang Dipinjam | Memanggil `admin.addLoan(bookId, memberId)` pada buku yang statusnya `isAvailable == false`.                                                                          | Sistem menolak transaksi peminjaman dan tidak membuat data `Loan` duplikat.                                                                      |
| **5** | Pengembalian Buku Tepat Waktu        | Memanggil `admin.returnBook(bookId)` sebelum atau tepat pada `dueDate`.                                                                                               | Status buku kembali tersedia (`markReturned()`), `isReturned = true`, dan total denda (`fine`) bernilai `0`.                                     |
| **6** | Pengembalian Buku Terlambat          | Membuat transaksi dengan `borrowDate` lampau menggunakan `admin.addLoan(bookId, memberId, borrowDate)`, lalu memanggil `admin.returnBook(bookId)` melewati `dueDate`. | Denda dihitung otomatis melalui `DailyFinePolicy` (`hari keterlambatan * finePerDay`), tersimpan di atribut `fine`, dan buku kembali tersedia.   |

## 5. Keputusan Desain (Design Decisions)

Arsitektur perangkat lunak pada proyek ini menerapkan prinsip-prinsip **Pemrograman Berorientasi Objek (PBO)** dan **SOLID**:

1. **Strategy Pattern pada Kebijakan Denda (`FinePolicy` & `DailyFinePolicy`)**
   - Perhitungan denda dipisahkan ke dalam antarmuka `FinePolicy` dengan metode `calculateFine(dueDate, returnDate)`.
   - Pendekatan ini memenuhi _Open/Closed Principle_: jika di masa depan perpustakaan ingin menambahkan skema denda baru (misalnya denda progresif atau bebas denda), pengembang cukup membuat kelas implementasi baru tanpa mengubah kode pada kelas `Library` maupun `Loan`.

2. **Abstraksi Entitas Pengguna (`User`)**
   - Antarmuka `User` mendefinisikan kontrak dasar identitas pengguna (`getId()` dan `getName()`) yang diimplementasikan oleh `Member` dan `Admin`, sehingga memudahkan pengelolaan identitas secara seragam.

3. **Pemisahan Tanggung Jawab (_Separation of Concerns_)**
   - **`Library`** berperan sebagai _repository_ penyimpan koleksi data (`books`, `members`, `loans`) dan penyedia operasi pencarian (`findBookById`, `findMemberById`, `findActiveLoanByBookId`).
   - **`Admin`** bertindak sebagai _service/controller_ yang mengatur alur bisnis (menambah buku, mendaftarkan anggota, memproses peminjaman dan pengembalian).
   - **`Loan`** mengelola siklus hidup satu transaksi peminjaman, termasuk konstanta durasi peminjaman standar (`LOAN_DURATION_DAYS = 7`).

4. **Enkapsulasi & Kontrol Akses Package-Private (`~`)**
   - Metode mutasi status internal seperti `Book.markBorrowed()`, `Book.markReturned()`, `Library.saveBook()`, dan `Loan.returnBook()` menggunakan _access modifier_ _package-private_ (`~`). Hal ini mencegah kode luar (seperti `Main`) mengubah status ketersediaan buku atau memanipulasi data penyimpanan secara langsung tanpa melewati validasi logika bisnis di kelas `Admin`.
