# ADR 0002: Strategi Pencarian dan Pengurutan

- Status: Diterima
- Tanggal: 2026-11-15
- Penulis: Kendra Fredlino Rahadi

## Konteks

Aplikasi perlu mencari putusan berdasarkan caseId atau nomor perkara, dan mengurutkan
data berdasarkan lama vonis. Data disimpan di `DynamicArray` dan jumlahnya 50 record.
Pencarian dan pengurutan ditulis sendiri, tanpa `Collections.sort`, `Arrays.sort`, atau `stream`.

## Keputusan

- Pencarian: linear search pada caseId dan nomor perkara, dengan jumlah langkah ditampilkan.
- Pengurutan: bubble sort berdasarkan vonis, bisa dari terpendek atau terlama.

## Alasan

- Bubble sort paling mudah kami pahami dan jelaskan: dua data bersebelahan dibandingkan,
  lalu ditukar jika urutannya salah.
- Kompleksitasnya O(n^2). Untuk 50 record berarti 1.225 perbandingan, masih ringan.
- Bubble sort stabil: putusan dengan vonis sama tetap dalam urutan semula.
- Linear search bekerja pada data yang belum terurut. Kompleksitasnya O(n), paling banyak
  50 langkah untuk 50 record.

## Alternatif yang dipertimbangkan

| Alternatif | Kelebihan | Kekurangan | Alasan ditolak |
|---|---|---|---|
| Binary search | O(log n) | Data harus terurut pada kunci yang dicari | Data harus diurutkan dulu untuk setiap kunci |
| Insertion sort | Cepat jika data hampir terurut | Tetap O(n^2) pada kasus terburuk | Bubble sort lebih mudah kami pahami |
| Merge sort | O(n log n) dan stabil | Butuh memori tambahan | Terlalu rumit untuk 50 record |

## Konsekuensi

- Positif: kode sederhana dan mudah dijelaskan.
- Negatif: pengurutan melambat jika data jauh lebih banyak dari 50 record.
- Di CLI, pengurutan mengubah urutan data di struktur utama. Di GUI, pengurutan memakai
  salinan sehingga urutan asli tetap.

## Bukti

- Kode: menu cari dan urut di `Main.java` dan `MainGUI.java`
- PR: #3 dan #4
