# Proyek Tugas Besar Algoritma dan Pemrograman
## Implementasi dan Analisis Perbandingan Algoritma Sorting dan Searching

## 1. Deskripsi Proyek

Proyek ini merupakan tugas besar mata kuliah Algoritma dan Pemrograman yang bertujuan untuk mengimplementasikan serta menganalisis perbandingan beberapa algoritma sorting dan searching.

Studi kasus yang digunakan adalah **Reservasi Hotel**, dengan atribut utama berupa `total_harga`.

Program dikembangkan menggunakan bahasa pemrograman Java melalui Visual Studio Code. Dataset yang digunakan berisi 10.000 data harga reservasi hotel yang dihasilkan menggunakan program Data Generator.

Pengujian dilakukan berdasarkan beberapa ukuran data, kondisi awal data, dan posisi target pencarian. Kinerja algoritma dianalisis berdasarkan waktu eksekusi dan jumlah perbandingan.

## 2. Tujuan Proyek

1. Mengimplementasikan algoritma Insertion Sort dan Merge Sort.
2. Mengimplementasikan algoritma pencarian sesuai ruang lingkup tugas.
3. Membandingkan kinerja algoritma berdasarkan ukuran dan kondisi data.
4. Mengukur waktu eksekusi menggunakan `System.nanoTime()`.
5. Menghitung jumlah perbandingan elemen secara konsisten.
6. Menyimpan hasil eksperimen untuk dianalisis dan divisualisasikan.
7. Menyusun laporan berdasarkan hasil pengujian yang benar-benar dilakukan.

## 3. Studi Kasus dan Dataset

**Studi kasus:** Reservasi Hotel

**Atribut yang diuji:** Total Harga

**Jumlah data:** 10.000 data

**Rentang nilai:** Rp200.000–Rp5.000.000

**Format dataset:** CSV

**Nama file:** `reservasi_hotel_10000.csv`

Dataset dihasilkan menggunakan `DataGenerator.java` dengan nilai acak yang memiliki rentang sesuai ketentuan proyek.

Kolom CSV:
- `index`: nomor indeks data.
- `total_harga`: nilai harga reservasi hotel.

## 4. Algoritma yang Digunakan

### 4.1 Sorting

| Algoritma | Keterangan |
|---|---|
| Insertion Sort | Mengurutkan data dengan menyisipkan elemen ke posisi yang tepat. |
| Merge Sort | Mengurutkan data menggunakan pendekatan divide and conquer. |

Kedua algoritma mendukung pengurutan:
- Ascending (ASC): terkecil ke terbesar.
- Descending (DESC): terbesar ke terkecil.

Untuk eksperimen perbandingan, hasil pengurutan menggunakan arah Ascending agar hasil kedua algoritma dapat dibandingkan secara konsisten.

### 4.2 Searching

Algoritma pencarian yang diimplementasikan sesuai pembagian kelompok:

| Algoritma | Kondisi Data |
|---|---|
| Linear Search | Dapat menggunakan data acak maupun terurut. |
| Fibonacci Search | Harus menggunakan data terurut Ascending. |

Target pencarian harus sama untuk algoritma yang dibandingkan.

## 5. Ketentuan Eksperimen

### 5.1 Ukuran Data

Eksperimen menggunakan empat ukuran data:

| Ukuran | Jumlah |
|---|---:|
| Kecil | 100 |
| Sedang | 1.000 |
| Besar | 5.000 |
| Sangat besar | 10.000 |

### 5.2 Kondisi Data untuk Sorting

| Kondisi | Keterangan |
|---|---|
| Random | Data asli dari Data Generator. |
| Ascending | Data terurut dari terkecil ke terbesar. |
| Descending | Data terurut dari terbesar ke terkecil. |

Seluruh kombinasi ukuran dan kondisi diuji menggunakan Insertion Sort dan Merge Sort.

Total skenario sorting: 2 algoritma × 4 ukuran × 3 kondisi = **24 skenario**.

### 5.3 Kondisi Target untuk Searching

| Kondisi Target | Keterangan |
|---|---|
| Awal | Target berada di posisi awal. |
| Tengah | Target berada di sekitar posisi tengah. |
| Akhir | Target berada di posisi akhir. |
| Tidak ditemukan | Target tidak terdapat dalam array. |

Seluruh kombinasi ukuran dan posisi target akan diuji menggunakan algoritma searching yang ditetapkan.

### 5.4 Pengukuran Kinerja

Pengukuran menggunakan:

```java
long startTime = System.nanoTime();

// Algoritma yang diuji

long endTime = System.nanoTime();
long executionTime = endTime - startTime;
```

Ketentuan:
- Minimal lima kali pengulangan untuk setiap skenario.
- Hasil waktu menggunakan rata-rata pengulangan.
- Waktu input/output dan pencetakan tidak dimasukkan dalam pengukuran.
- Sorting menghitung setiap perbandingan dua elemen.
- Searching menghitung setiap pemeriksaan nilai terhadap target.
- Kondisi array awal harus dipulihkan sebelum pengulangan berikutnya.

## 6. Struktur Folder Proyek

Struktur proyek yang direncanakan:

```text
TB/
├── results/
│   ├── output-DataGenerator.txt
│   ├── reservasi_hotel_10000.csv
│   ├── sorting_results.csv
│   └── searching_results.csv
│
├── graphs/
│   ├── grafik_skala_linear.png
│   ├── grafik_skala_logaritmik.png
│   ├── grafik_bigo_sorting.png
│   ├── sorting_comparison.png
│   ├── sorting_bigo_validation.png
│   └── searching_comparison.png
│
├── scripts/
│   └── generate_analysis_graphs.py
│
├── laporan/
│   └── analisis_eksperimen.md
│
└── src/
    ├── DataGenerator.java
    ├── DataHarga.java
    ├── InsertionSort.java
    ├── MergeSort.java
    ├── LinearSearch.java
    ├── FibonacciSearch.java
    ├── Experiment.java
    ├── SearchingExperiment.java
    └── Main.java
```

Catatan: `DataHarga.java` merupakan file dari implementasi awal yang belum digunakan oleh modul eksperimen akhir dan masih perlu ditinjau.

