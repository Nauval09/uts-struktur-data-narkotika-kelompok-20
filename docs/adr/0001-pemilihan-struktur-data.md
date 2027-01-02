# ADR 0001: Pemilihan Struktur Data

- Status: Diterima
- Tanggal: 2026-11-15
- Penulis: Muhammad Nauval Adiulhaq

## Konteks

Aplikasi mengelola 50 putusan pengadilan narkotika. Operasi yang dibutuhkan: tambah, hapus,
cari, filter, urut, audit, dan ekspor. Struktur data harus generic dan dibuat sendiri,
tanpa koleksi bawaan Java seperti ArrayList, HashMap, LinkedList, dan Stack.

Aplikasi juga perlu menampilkan riwayat operasi dari yang terbaru, sehingga butuh
penyimpanan dengan urutan LIFO (terakhir masuk, pertama keluar).

## Keputusan

Kami memakai dua struktur buatan sendiri:

1. `DynamicArray<T>` sebagai struktur utama penyimpan data putusan.
2. `CustomStack<T>` untuk menyimpan riwayat audit operasi pengguna.

Keduanya generic. `DynamicArray` mengimplementasikan interface `StrukturData`, sedangkan
`CustomStack` berdiri sendiri karena operasinya berbeda (push, pop, peek).

## Alasan

- Array dinamis memberi akses berdasarkan indeks O(1), sehingga cocok untuk membaca,
  mengurutkan, memfilter, dan mengekspor seluruh data.
- Penambahan di akhir bernilai amortized O(1) karena kapasitas dikali 2 saat penuh,
  dimulai dari 10.
- Data hanya 50 record, sehingga operasi O(n) seperti hapus di tengah masih ringan.
- Stack hanya bekerja di satu ujung. Pop dan peek O(1), push amortized O(1).
- `CustomStack` memakai array sendiri dan tidak bergantung pada `DynamicArray`.

## Alternatif yang dipertimbangkan

| Alternatif | Kelebihan | Kekurangan | Alasan ditolak |
|---|---|---|---|
| Linked list | Tidak perlu resize | Akses berdasarkan indeks O(n) | Aplikasi lebih sering membaca dan mengurutkan seluruh data |
| Hash table | Pencarian kunci rata-rata O(1) | Tidak berurutan, perlu menangani tabrakan | Manfaatnya kecil untuk 50 record |
| Binary search tree | Cari dan tambah O(log n) saat seimbang | Bisa timpang, hapus lebih rumit | Terlalu rumit untuk skala data ini |
| Array statis | Paling sederhana | Kapasitas tetap | Jumlah data bisa bertambah |

## Konsekuensi

- Positif: implementasi sederhana, akses indeks cepat, dan mudah diuji.
- Negatif: resize menyalin seluruh elemen, sedangkan sisip dan hapus di tengah O(n)
  karena elemen harus digeser.
- Strategi pencarian dan pengurutan dibahas di ADR 0002.

## Bukti

- Issue: #2
- PR: #3
- Kode: `DynamicArray.java`, `CustomStack.java`, `StrukturData.java`
