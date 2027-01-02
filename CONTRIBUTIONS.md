# Kontribusi Anggota Kelompok

Kelompok 20. Bukti diambil dari riwayat git, Issue, Pull Request, dan review di repositori ini.

| Nama | NIM | Peran & Kontribusi | Issue / PR |
|---|---|---|---|
| Muhammad Nauval Adiaulhaq (`Nauval09`) | 202510370110142 | Ekstraksi data putusan 1-25 ke CSV; pengisian dan review silang `docs/data-provenance.csv`; unit test struktur data; validasi impor; ADR 0001; trace manual | [Daftar PR Nauval](https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pulls?q=is%3Apr+author%3ANauval09) |
| Kendra Fredlino Rahadi (`kendraicikiwir`) | 202510370110114 | Ekstraksi data putusan 26-50 ke CSV; pengisian dan review silang `docs/data-provenance.csv`; model, service, dan struktur data kustom; CLI dan GUI; filter gabungan; riwayat audit; ADR 0002 | [Daftar PR Kendra](https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pulls?q=is%3Apr+author%3Akendraicikiwir) |

## Rincian per anggota

### Muhammad Nauval Adiaulhaq (`Nauval09`)

**Ekstraksi data**
- Data putusan 1-25: `data/putusan1-25.csv` (branch `putusan1-25`)
- Review silang: nilai provenance yang diekstrak anggota lain ditandai dengan reviewer Nauval

**Provenance**
- Pengisian dan pembaruan `docs/data-provenance.csv`, misalnya commit `f463fd1`

**Implementasi / Pengujian / Dokumentasi**
- Perbaikan tuntutan dan vonis PUT-011 sampai PUT-025: [#19]
- Unit test `DynamicArray` dan `CustomStack`: [#21], [#24]
- ADR 0001 pemilihan struktur data: [#22]
- Validasi data ganda dan angka negatif saat impor: [#26]
- Penyamaran nama terdakwa PUT-017: [#28]
- Log penggunaan AI bagian Nauval: [#29]
- Perbaikan temuan review struktur data dan validasi: [#32]
- Jenis narkotika PUT-025 dan halaman provenance: [#35], [#37]
- Trace manual `DynamicArray`: [#39]

**Pull Request dibuat:** [#4], [#6], [#19], [#21], [#22], [#24], [#26], [#28], [#29], [#32], [#35], [#37], [#39]

**Review diberikan (dengan komentar spesifik):** [#9], [#10], [#12], [#13], [#14], [#30], [#33], [#40]

### Kendra Fredlino Rahadi (`kendraicikiwir`)

**Ekstraksi data**
- Data putusan 26-50: `data/putusan25-50.csv` (branch `putusan25-50`)
- Melengkapi data vonis putusan 18-25: `eb512da`, `636b3e7`, `615fcee`
- Review silang provenance

**Implementasi**
- Model, service, dan struktur data kustom (`DynamicArray`, `CustomStack`, `StrukturData`): `7aca91e`
- Perbaikan merge dan pembaruan `Main.java`: `83515a4`
- GUI (`MainGUI.java`) dan pembaruan kode di `src`: `8941170`
- `.gitignore` dan pembersihan folder `target`: `7366a4d`
- Riwayat audit untuk operasi CLI: [#12]
- Pencegahan CLI berhenti saat input submenu bukan angka: [#30]
- Distribusi jenis narkotika di agregasi: [#33]
- Filter gabungan jenis dan rentang vonis: [#40]

**Data dan dokumentasi**
- Perbaikan provenance dan data: [#9], [#43]
- Penyamaran nama terdakwa PUT-026 dan PUT-028: [#10]
- README: [#13]
- ADR 0002 strategi pencarian dan pengurutan: [#14]

**Pull Request dibuat:** [#3], [#5], [#7], [#8], [#9], [#10], [#12], [#13], [#14], [#30], [#33], [#40], [#43]

**Review diberikan (dengan komentar spesifik):** [#19], [#21], [#22], [#24], [#26], [#28], [#29], [#32], [#35], [#37], [#39], [#42]

[#3]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/3
[#4]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/4
[#5]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/5
[#6]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/6
[#7]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/7
[#8]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/8
[#9]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/9
[#10]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/10
[#12]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/12
[#13]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/13
[#14]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/14
[#19]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/19
[#21]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/21
[#22]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/22
[#24]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/24
[#26]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/26
[#28]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/28
[#29]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/29
[#30]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/30
[#32]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/32
[#33]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/33
[#35]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/35
[#37]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/37
[#39]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/39
[#40]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/40
[#42]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/42
[#43]: https://github.com/Nauval09/uts-struktur-data-narkotika-kelompok-20/pull/43
