# Log Penggunaan AI (AI Usage Documentation)
**Proyek:** UTS Struktur Data - Aplikasi Manajemen Putusan Narkotika  
**Kelompok:** 20  
**Program Studi / Kelas:** Ilmu Komputer / Teknik Informatika  

Dokumen ini mencatat seluruh riwayat interaksi, penggunaan prompt, keluaran (*output*), serta bentuk modifikasi manual yang dilakukan bersama bantuan kecerdasan buatan (Gemini & Claude) selama proses pengembangan proyek berlangsung.

---

## Ringkasan Transparansi Penggunaan AI
Kecerdasan buatan digunakan secara kolaboratif sebagai *co-pilot* teknis untuk:
1. Membimbing alur kerja proyek (mulai dari pencarian dataset putusan PN Mataram, validasi nomor perkara, hingga ekstraksi data ke format CSV).
2. Menyusun dokumen arsitektur (*Architecture Decision Record* / ADR) seperti pemilihan struktur *Custom Dynamic Array* tanpa *Collection Framework* bawaan Java.
3. Merancang struktur direktori proyek standar Maven, konfigurasi `pom.xml`, serta skrip pembantu (*Python scripts*).
4. Menyelesaikan kendala teknis pengelolaan repositori Git/GitHub (konfigurasi identitas, *branch*, *commit*, dan *push*).

---

## Log Interaksi & Riwayat Penggunaan

### 1. Tahap Inisialisasi & Pengumpulan Dataset (12 November 2026)
* **Anggota / Alat:** Kendra dan Nauval / Gemini dan Claude
* **Aktivitas:** Diskusi mengenai perencanaan proyek, validasi jumlah data (50 putusan narkotika), dan panduan pencarian serta pengunduhan dokumen dari Direktori Putusan MA (fokus PN Mataram).
* **Prompt / Topik:** *"Apakah butuh 50 putusan?", "Cara mencari putusan PN Mataram narkotika", dan pengecekan format dakwaan UU 35/2009.*
* **Output AI:** Panduan langkah demi langkah penyaringan data, tips penamaan file, serta penjelasan mengenai pentingnya memastikan nomor perkara unik dan menghindari kasus psikotropika di luar fokus utama.
* **Modifikasi / Validasi Manual:** Mengunduh 50 dokumen PDF putusan secara mandiri dan membaginya antar anggota kelompok.

### 2. Pengolahan Data & Penyusunan Provenance (12 – 15 November 2026)
* **Anggota / Alat:** Kendra dan Nauval / Gemini dan Claude
* **Aktivitas:** Ekstraksi data putusan PDF ke dalam format CSV (`data/putusan-50.csv`) dan penyusunan catatan sumber data (`docs/data-provenance.csv`).
* **Prompt / Topik:** Meminta bantuan AI untuk menyusun format kode unik (`PUT-001`, `TRD-001`), konversi satuan hukuman, serta memvalidasi data CSV dari PUT-025 hingga PUT-050.
* **Output AI:** Pembuatan draf baris CSV, tabel halaman sumber, kode skrip Python (`make_provenance.py`), serta identifikasi temuan validasi data.
* **Modifikasi / Validasi Manual:** Memeriksa ulang keakuratan isi CSV terhadap dokumen putusan asli, memperbarui file `data-provenance.csv` di GitHub, dan memastikan format kolom sesuai spesifikasi tugas.

### 3. Perancangan Struktur Proyek & Konfigurasi Maven (13 November 2026)
* **Anggota / Alat:** Kendra dan Nauval / Gemini dan Claude
* **Prompt ke AI:** 
  > *"Buat struktur direktori untuk UTS struktur data kelompok 20 dengan package `pm.mataram`, lengkap dengan `pom.xml` yang menggunakan JUnit 5 dan folder dokumentasi ADR."*
* **Output AI:** Menghasilkan rancangan direktori berstandar Maven (`src/main/java/pm/mataram`, `src/test/java/pm/mataram`, `data/`, `docs/adr/`, dll.) beserta draf `pom.xml` (Java 17 & JUnit 5).
* **Modifikasi / Validasi Manual:** Menyesuaikan versi kompiler di `pom.xml` agar selaras dengan perangkat lokal masing-masing anggota kelompok.

### 4. Penyusunan Dokumentasi ADR (Architecture Decision Record) (14 November 2026)
* **Anggota / Alat:** Kendra dan Nauval / Gemini dan Claude
* **Prompt ke AI:** 
  > *"Tolong buatkan draf ADR 001 mengenai pemilihan struktur data karena tugas tidak boleh menggunakan Collection Framework bawaan Java."*
* **Output AI:** Membuat draf `001-pemilihan-struktur-data.md` yang membandingkan *Custom Dynamic Array* dan *Custom Linked List* beserta analisis kompleksitas waktunya.
* **Modifikasi / Validasi Manual:** Menyelaraskan isi keputusan dengan kesepakatan kelompok untuk menggunakan *Custom Dynamic Array* yang membungkus tipe objek `Putusan`.

### 5. Pengelolaan Git, GitHub & Troubleshooting Terminal (12 – November 2026)
* **Anggota / Alat:** Kendra dan Nauval / Gemini dan Claude
* **Aktivitas:** Mengatasi kendala koneksi repositori, pembuatan *branch*, serta error saat melakukan *commit*.
* **Prompt / Topik:** *"Kenapa tidak bisa commit? Muncul pesan error 'Make sure you configure your user.name and user.email in git'."*
* **Output AI:** Panduan konfigurasi identitas Git (`git config --global`) serta langkah-langkah *add*, *commit*, dan *push* via terminal VS Code.
* **Modifikasi / Validasi Manual:** Menjalankan perintah terminal menggunakan identitas akun GitHub masing-masing kontributor.

### 6. Pemeriksaan Data dan Perbaikan Aplikasi (2 Januari 2027)
* **Anggota / Alat:** Kendra / Claude
* **Tujuan:** Memeriksa kesesuaian repositori dengan panduan, mencocokkan data PUT-026 s.d. PUT-050 dengan PDF, dan melengkapi audit CLI.
* **Prompt / Topik:** *"Cek apakah hasil kerja sudah sesuai panduan"* dan cara mencatat operasi CLI ke riwayat audit.
* **Output AI yang digunakan:** Daftar nilai yang tidak cocok beserta nilai dan halaman PDF, baris kode pencatatan audit di `Main.java`, dan kalimat perbaikan README.
* **Perubahan yang dilakukan:** Memperbaiki vonis, tuntutan, dan berat di CSV serta provenance, menyamarkan nama, dan memasang kode audit.
* **Cara verifikasi:** Kendra membuka halaman PDF untuk PUT-028 dan PUT-032 s.d. PUT-040, lalu memastikan nilainya sama dengan CSV dan provenance.


### 7. Perbaikan Data, ADR, dan Pengujian (2 Januari 2027)
* **Anggota / Alat:** Nauval / Claude
* **Tujuan:** Mencocokkan data PUT-001 s.d. PUT-025 dengan PDF, melengkapi ADR 0001, serta membuat unit test dan validasi impor.
* **Prompt / Topik:** Cara mencocokkan data putusan dengan PDF, membuat unit test untuk struktur data, dan menolak data yang salah saat impor CSV.
* **Output yang digunakan:** Daftar nilai yang tidak cocok beserta halaman PDF, teks ADR 0001, kode `DynamicArrayTest`, `CustomStackTest`, `PutusanServiceTest`, method `validasi`, dan perapian kalimat review.
* **Perubahan yang dilakukan:** Memperbaiki tuntutan dan vonis enam putusan beserta provenance, menyamarkan PUT-017, serta memasang test dan validasi impor (PR #19, #21, #22, #24, #26, #28).
* **Cara verifikasi:** Nauval mencocokkan enam putusan tersebut dengan halaman PDF dan menjalankan `mvn test`.

### 8. Trace, Unit Test Service, dan Halaman Sumber (2 Januari 2027)
* **Anggota / Alat:** Nauval / Claude
* **Tujuan:** Membuat trace manual, menambah test untuk `PutusanService`, memperbaiki temuan review, dan membetulkan provenance PUT-001 s.d. PUT-025.
* **Prompt / Topik:** Cara menelusuri `remove` dan `insert` di `DynamicArray`, membuat test tambah, hapus, dan cari, serta mencari halaman sumber vonis, denda, dan pasal di PDF.
* **Output yang digunakan:** Teks trace, kode test, kode perbaikan `CustomStack` dan `validasi`, daftar halaman sumber, file provenance yang sudah dibetulkan, serta perapian kalimat review dan CONTRIBUTIONS.
* **Perubahan yang dilakukan:** PR #32, #35, #37, #39, #42, #44, #49, dan #51. Vonis PUT-018 dan PUT-019 diubah menjadi 0 karena tidak tertulis di PDF.
* **Cara verifikasi:** Nauval menjalankan `mvn test` (20 test lulus) dan membuka PDF 356 dan 324 hal. 29 untuk memastikan lama pidananya kosong.

### 9. Filter, Agregasi, Data, dan Dokumentasi (2 Januari 2027)
* **Anggota / Alat:** Kendra / Claude
* **Tujuan:** Melengkapi fitur CLI dan GUI, membetulkan data PUT-026 s.d. PUT-050, serta melengkapi dokumentasi.
* **Prompt / Topik:** Cara membuat filter gabungan, menangani input menu yang salah, menghitung distribusi jenis dan rata-rata vonis, mencocokkan pasal dan berat dengan PDF, serta menyusun ADR 0002.
* **Output yang digunakan:** Kode di `Main.java` dan `MainGUI.java`, daftar nilai yang tidak cocok beserta halaman PDF, teks ADR 0002, README, CONTRIBUTIONS, kalimat review, dan gambar di `docs/demo` yang dibuat dari output program.
* **Perubahan yang dilakukan:** PR #14, #30, #33, #40, #43, #45, #46, #47, #48, #50, #52, dan #53. Rata-rata vonis hanya menghitung putusan yang vonisnya tertulis.
* **Cara verifikasi:** Kendra menjalankan `mvn test` (20 test lulus), mencoba menu 3, 4, dan 5 di CLI, serta membuka PDF 181 hal. 3 dan PDF 220 hal. 6 untuk mencocokkan berat.

### 10. Halaman Sumber dan Verifikasi Vonis serta Berat (2 Januari 2027)
* **Anggota / Alat:** Kendra dan Nauval / Claude
* **Tujuan:** Membetulkan halaman sumber berat dan jenis narkotika, serta memverifikasi vonis dan berat 50 putusan.
* **Prompt / Topik:** Cara mencari halaman sumber di PDF dan mempercepat pencocokan vonis dan berat dengan PDF.
* **Output yang digunakan:** Daftar halaman sumber, halaman berisi potongan PDF untuk pencocokan, file provenance yang sudah diperbarui, serta kalimat PR, review, dan CONTRIBUTIONS.
* **Perubahan yang dilakukan:** PR #56, #57, #58, #59, #60, #62, dan #63. Berat PUT-026 diubah dari 3.215 menjadi 2.070 gram.
* **Cara verifikasi:** Kendra mencocokkan vonis dan berat PUT-001 s.d. PUT-025, dan Nauval PUT-026 s.d. PUT-050, dengan potongan halaman PDF. Kolom lain masih berstatus `pending`.

---

## Pernyataan Integritas Akademik
Seluruh anggota kelompok 20 menyatakan bahwa kode inti, logika program, pengujian, serta pemahaman atas seluruh baris kode yang diserahkan untuk penilaian UTS ini telah ditelaah, dipahami, dan diverifikasi secara mandiri. Bantuan AI murni dimanfaatkan sebagai sarana referensi teknis, dokumentasi pendukung, dan akselerasi alur kerja pengembangan perangkat lunak.

