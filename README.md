# FreelanceKampus (GUI JavaFX)
Nama: Zahra Chintya Bela | NPM: 2517052012

Marketplace jasa untuk mahasiswa: penyedia menawarkan jasa, pemesan memesan, status pesanan berjalan
Diajukan -> Diterima -> Dikerjakan -> Selesai.

## Struktur (MVC)
- `model/` : `Pengguna` -> `Penyedia`, `Pemesan`; `Jasa`; `Pesanan` (data + aturan status + validasi)
- `controller/` : `FreelanceController` (validasi input, tambah jasa, buat & proses pesanan)
- `view/` : `HalamanDepan`, `HalamanPenyedia`, `HalamanPemesan` (layout JavaFX tanpa logika bisnis), `HalamanDashboard` (kerangka bersama Penyedia & Pemesan), dan `Tema` (warna & helper tampilan)
- `App.java` : merangkai controller + halaman view dan mengatur perpindahan halaman
- `Launcher.java` : titik masuk aplikasi

## Prasyarat
JDK 17+ dan Maven 3.8+.

## Menjalankan program
```
mvn clean javafx:run
```
atau klik kanan `Launcher.java` > Run File di IDE.

## Menjalankan pengujian (JUnit 5)
```
mvn test
```
Tes ada di `src/test/java/com/mycompany/freelancekampus/` (model dan controller): skenario normal,
kasus batas (harga 0, harga di atas batas Integer, indeks di luar daftar, status belum sesuai), dan
exception (input tidak valid).

## Code Review & Debugging
Review kode (dibantu pembacaan ulang seluruh source dan pengecekan Javadoc dengan `javadoc -Xdoclint:all`) menemukan
tiga masalah, semuanya diperbaiki dan dikunci dengan tes. **(1) Bug validasi harga:** `Integer.parseInt` membuat harga
di atas 2.147.483.647 (mis. `99999999999`) ditolak dengan pesan menyesatkan "harus berupa angka", padahal inputnya angka.
Penyebabnya `NumberFormatException` dipakai untuk dua kasus berbeda; kini format dicek lebih dulu dengan regex, nilai
dibaca dengan `BigInteger`, dan ada pesan terpisah untuk "harus lebih dari 0" dan "terlalu besar" (batas
`HARGA_MAKSIMUM` = Rp1 triliun, yang juga menjaga nilai tetap akurat saat disimpan sebagai `double`). **(2) Edge case
indeks:** `buatPesanan`, `prosesPesanan`, dan `selesaikanPesanan` hanya memeriksa indeks negatif, sehingga indeks di atas
ukuran daftar melempar `IndexOutOfBoundsException` yang tidak ditangkap `Tema.jalankan`; sekarang dicek dan dilaporkan
sebagai `IllegalArgumentException` dengan pesan yang bisa ditampilkan di Alert. **(3) Dokumentasi:** getter/setter di
model dan controller serta kelas dan method tes belum punya Javadoc; semuanya sudah dilengkapi. Tes baru
(`FreelanceControllerTest`, `JasaTest`, `PenggunaTest`) mencakup tiap temuan di atas.
