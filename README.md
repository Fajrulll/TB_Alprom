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

## 6. Roadmap Pengerjaan

### Tahap 1 — Persiapan Proyek dan Dataset

- [x] Menentukan studi kasus Reservasi Hotel.
- [x] Menentukan atribut yang digunakan, yaitu `total_harga`.
- [x] Menentukan jumlah data sebanyak 10.000.
- [x] Membuat program `DataGenerator.java`.
- [x] Menghasilkan dataset CSV.
- [x] Memeriksa hasil awal Data Generator.

### Tahap 2 — Implementasi Sorting

- [x] Membuat `InsertionSort.java`.
- [x] Menggunakan struktur data `int[]`.
- [x] Membuat salinan array agar data asli tidak berubah.
- [x] Menambahkan penghitung perbandingan.
- [x] Menambahkan dukungan ASC dan DESC.
- [x] Menguji Insertion Sort.
- [x] Membuat `MergeSort.java`.
- [x] Menambahkan penghitung perbandingan Merge Sort.
- [x] Menambahkan dukungan ASC dan DESC.
- [x] Menguji Merge Sort.
- [x] Menyesuaikan `Main.java` untuk memilih algoritma sorting.
- [x] Menambahkan pilihan ASC dan DESC pada menu utama.
- [x] Menambahkan pengukuran waktu eksekusi pada menu utama.

### Tahap 3 — Eksperimen Sorting

- [x] Menentukan empat ukuran data pengujian.
- [x] Menentukan tiga kondisi data: Random, Ascending, dan Descending.
- [x] Menentukan minimal lima kali pengulangan.
- [x] Menentukan format tabel hasil eksperimen.
- [x] Membuat rancangan `Experiment.java`.
- [x] Menguji seluruh 24 skenario eksperimen.
- [x] Memvalidasi hasil perbandingan kedua algoritma.
- [x] Memastikan hasil eksperimen tersimpan dengan benar.
- [x] Memeriksa dan mengolah `sorting_results.csv`.

### Tahap 4 — Implementasi Searching

- [x] Membuat `LinearSearch.java`.
- [x] Membuat `FibonacciSearch.java`.
- [x] Menambahkan penghitung pemeriksaan nilai terhadap target.
- [x] Menambahkan pengukuran waktu eksekusi.
- [x] Menguji setiap algoritma secara terpisah.
- [x] Mengintegrasikan menu Searching ke `Main.java`.

### Tahap 5 — Eksperimen Searching

- [x] Menentukan target awal.
- [x] Menentukan target tengah.
- [x] Menentukan target akhir.
- [x] Menentukan target yang tidak ditemukan.
- [x] Memastikan target identik untuk algoritma yang dibandingkan.
- [x] Menguji seluruh kombinasi ukuran dan posisi target.
- [x] Melakukan minimal lima pengulangan.
- [x] Menghitung rata-rata waktu dan jumlah pemeriksaan.
- [x] Menyimpan hasil eksperimen ke CSV.

### Tahap 6 — Analisis dan Visualisasi

- [x] Membandingkan waktu eksekusi algoritma sorting.
- [x] Membandingkan jumlah perbandingan algoritma sorting.
- [x] Membandingkan waktu eksekusi algoritma searching.
- [x] Membandingkan jumlah pemeriksaan algoritma searching.
- [x] Membuat grafik hasil eksperimen.
- [x] Menganalisis pengaruh ukuran data.
- [x] Menganalisis pengaruh kondisi awal data.
- [x] Menghubungkan hasil eksperimen dengan kompleksitas Big-O.

### Tahap 7 — Penyusunan Laporan dan Finalisasi

- [x] Menyusun pendahuluan.
- [x] Menyusun landasan teori.
- [x] Menjelaskan implementasi algoritma.
- [x] Menyajikan hasil eksperimen.
- [x] Menyusun analisis dan pembahasan.
- [x] Menyusun kesimpulan.
- [x] Menyusun draf laporan lengkap (`laporan-proyek.docx`, disimpan terpisah untuk pengumpulan).
- [x] Melengkapi identitas sampul dan mengekspor laporan akhir ke PDF (pengumpulan terpisah).
- [x] Melakukan pengujian akhir program.
- [x] Memeriksa struktur proyek (termasuk meninjau `DataHarga.java`).
- [x] Memperbarui repositori GitHub dengan laporan akhir.
- [x] Menyiapkan presentasi atau demonstrasi.

## 7. Struktur Folder Proyek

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

## 8. Status Pengerjaan Saat Ini

**Tahap terakhir yang dikerjakan: Tahap 7 (Penyusunan Laporan dan Finalisasi — selesai).**

| Komponen | Status |
|---|---|
| Data Generator | Selesai dan sudah diperiksa |
| Dataset CSV | Sudah tersedia |
| Insertion Sort | Implementasi dan pengujian selesai |
| Merge Sort | Implementasi dan pengujian selesai |
| Pilihan ASC/DESC | Selesai dan sudah diperiksa |
| Main.java | Integrasi sorting dan searching selesai |
| Pengukuran waktu pada Main | Sudah ditambahkan |
| Experiment.java | Selesai dan sudah dijalankan ulang |
| Hasil eksperimen sorting | Selesai dan sudah divalidasi (24 skenario di `results/sorting_results.csv`) |
| Linear Search | Implementasi dan pengujian selesai |
| Fibonacci Search | Implementasi dan pengujian selesai |
| Eksperimen searching | Selesai dan sudah dijalankan (32 skenario di `results/searching_results.csv`) |
| Grafik dan analisis | Selesai (`graphs/*.png`, `scripts/generate_analysis_graphs.py`, `laporan/analisis_eksperimen.md`) |
| Grafik laporan terbaru | Selesai (`graphs/grafik_skala_linear.png`, `graphs/grafik_skala_logaritmik.png`, `graphs/grafik_bigo_sorting.png` dari CSV terbaru) |
| Laporan akhir | Selesai (disimpan dan dikumpulkan terpisah dari repositori) |

## 9. Prioritas Pengerjaan Berikutnya

Urutan pekerjaan terdekat (finalisasi Tahap 7):

1. Melengkapi identitas sampul & meninjau isi laporan, lalu mengekspornya ke PDF untuk pengumpulan terpisah.
2. Melakukan pengujian akhir program (`Main.java`).
3. Memeriksa struktur proyek (termasuk meninjau `DataHarga.java` serta menyelaraskan `laporan/analisis_eksperimen.md` bila diperlukan agar waktu *sorting*-nya sama persis dengan `results/sorting_results.csv`).
4. Memperbarui repositori GitHub (`TB_Alprom`) dengan laporan akhir.
5. Menyiapkan presentasi atau demonstrasi.

## 10. Catatan Kerja Kelompok

Proyek dikerjakan secara bertahap dan setiap anggota kelompok perlu memastikan bahwa implementasi dan hasil pengujian sudah diperiksa sebelum dinyatakan selesai.

Setiap perubahan kode sebaiknya:
- Memiliki nama file dan fungsi yang jelas.
- Diuji sebelum digabungkan dengan program utama.
- Tidak mengubah dataset asli secara tidak sengaja.
- Mengikuti definisi perbandingan yang konsisten.
- Menyertakan hasil pengujian yang dapat diperiksa.

**Catatan:** README ini merupakan dokumentasi progres saat ini. Status pekerjaan akan diperbarui sesuai hasil implementasi, pengujian, dan integrasi berikutnya.
