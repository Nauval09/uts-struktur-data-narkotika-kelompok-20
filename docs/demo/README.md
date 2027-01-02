# Bukti Uji Skenario

Keluaran CLI dari commit `6cacb06`, dijalankan berurutan dalam satu sesi.

| No | Skenario | Hasil | Bukti |
|---|---|---|---|
| 1 | Muat 50 record | 50 putusan termuat | [1](1.png) |
| 2 | Cari data ada, tidak ada, dan posisi batas | PUT-025 ketemu (25 langkah), PUT-999 tidak ketemu, PUT-001 (1 langkah), PUT-050 (50 langkah) | [2](2.png) |
| 3 | Hapus elemen pertama, tengah, dan terakhir | Sisa 47, elemen pertama menjadi PUT-002 | [3a](3a.png), [3b](3b.png) |
| 4 | Tambah kembali tiga record | Kembali 50, ketiganya berada di urutan akhir | [4a](4a.png), [4b](4b.png) |
| 5 | Filter gabungan sabu, vonis 80-120 bulan | PUT-015 (84 bulan) dan PUT-027 (96 bulan), sama dengan provenance | [5](5.png) |
| 6 | Telusuri stack riwayat audit | Dibuka dua kali, urutan tetap sama | [6](6.png) |
| 7 | Masukkan record tidak valid | Tanggal `31-12-2026` ditolak, data tetap 50 | [7a](7a.png), [7b](7b.png) |

Pada skenario 4, isi kolom pasal, barang bukti, dan keadaan disingkat. Data itu hanya ada selama program berjalan.
