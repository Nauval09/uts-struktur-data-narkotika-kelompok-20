# Trace Manual DynamicArray

Data awal: `A, B, C, D` (size 4). Tanda `-` berarti kosong.

## Hapus data pertama: remove(0)

| Langkah | [0] | [1] | [2] | [3] | size |
|---|---|---|---|---|---|
| Awal | A | B | C | D | 4 |
| i=0, [1] disalin ke [0] | B | B | C | D | 4 |
| i=1, [2] disalin ke [1] | B | C | C | D | 4 |
| i=2, [3] disalin ke [2] | B | C | D | D | 4 |
| Posisi terakhir dikosongkan | B | C | D | - | 3 |

Pergeseran: 3 kali.

## Hapus data tengah: remove(1)

| Langkah | [0] | [1] | [2] | [3] | size |
|---|---|---|---|---|---|
| Awal | A | B | C | D | 4 |
| i=1, [2] disalin ke [1] | A | C | C | D | 4 |
| i=2, [3] disalin ke [2] | A | C | D | D | 4 |
| Posisi terakhir dikosongkan | A | C | D | - | 3 |

Pergeseran: 2 kali.

## Hapus data terakhir: remove(3)

| Langkah | [0] | [1] | [2] | [3] | size |
|---|---|---|---|---|---|
| Awal | A | B | C | D | 4 |
| Posisi terakhir dikosongkan | A | B | C | - | 3 |

Pergeseran: 0 kali.

## Sisip di tengah: insert(1, X)

| Langkah | [0] | [1] | [2] | [3] | [4] | size |
|---|---|---|---|---|---|---|
| Awal | A | B | C | D | - | 4 |
| i=4, [3] disalin ke [4] | A | B | C | D | D | 4 |
| i=3, [2] disalin ke [3] | A | B | C | C | D | 4 |
| i=2, [1] disalin ke [2] | A | B | B | C | D | 4 |
| X ditaruh di [1] | A | X | B | C | D | 5 |

Pergeseran: 3 kali.

## Kesimpulan

Makin dekat ke awal, makin banyak data yang digeser. Hapus data pertama butuh size - 1
pergeseran, jadi O(n). Hapus data terakhir tidak butuh pergeseran, jadi O(1).
