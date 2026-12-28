# Analisis dan Visualisasi Hasil Eksperimen (Tahap 6)

Dokumen ini menyajikan analisis perbandingan kinerja algoritma **Sorting** (Insertion Sort & Merge Sort) dan **Searching** (Linear Search & Fibonacci Search) berdasarkan hasil pengujian aktual pada studi kasus **Reservasi Hotel** (atribut `total_harga`).

Sumber data:
- Dataset: [`results/reservasi_hotel_10000.csv`](../results/reservasi_hotel_10000.csv) (10.000 data, rentang aktual Rp200.046–Rp4.999.531, rata-rata Rp2.604.560,43, simpangan baku Rp1.378.771,80, median Rp2.594.570,50, nilai unik 9.984)
- Hasil Sorting: [`results/sorting_results.csv`](../results/sorting_results.csv) (24 skenario)
- Hasil Searching: [`results/searching_results.csv`](../results/searching_results.csv) (32 skenario)
- Skrip visualisasi: [`scripts/generate_analysis_graphs.py`](../scripts/generate_analysis_graphs.py)

---

## 1. Metodologi Pengukuran

Seluruh eksperimen dijalankan menggunakan Java (`Experiment.java` dan `SearchingExperiment.java`) dengan ketentuan:
- Pengukuran waktu menggunakan `System.nanoTime()` di luar operasi baca/tulis berkas (I/O) dan pencetakan terminal.
- Setiap skenario menjalankan **1 kali pemanasan JVM** (tidak dihitung) diikuti **5 kali pengulangan** yang dirata-ratakan.
- Pada **Sorting**, kedua algoritma selalu dijalankan pada arah pengurutan **Ascending** menggunakan salinan array (`originalData.clone()`) sehingga kondisi awal tidak berubah antar pengulangan. Penghitung `comparisons` mencatat setiap perbandingan dua elemen (`data[j] > key` pada Insertion Sort dan `leftArray[i] <= rightArray[j]` pada Merge Sort).
- Pada **Searching**, seluruh algoritma memakai array terurut Ascending dan target yang **identik** untuk setiap kombinasi ukuran (`100`, `1.000`, `5.000`, `10.000`) dan posisi target (`Awal`, `Tengah`, `Akhir`, `Tidak ditemukan`). Penghitung `comparisons` mencatat setiap pemeriksaan elemen array terhadap `target`.

---

## 2. Analisis Perbandingan Algoritma Sorting

### 2.1 Visualisasi Sorting

![Perbandingan Kinerja Algoritma Sorting](../graphs/sorting_comparison.png)

![Validasi Kompleksitas Big-O dan Rasio Performa Sorting](../graphs/sorting_bigo_validation.png)

### 2.2 Tabel Ringkasan Hasil Eksperimen Sorting

| Ukuran ($n$) | Kondisi | Insertion Sort Waktu (ns) | Insertion Sort Perbandingan | Merge Sort Waktu (ns) | Merge Sort Perbandingan | Rasio Waktu (Ins ÷ Mrg) | Rasio Perbandingan (Ins ÷ Mrg) |
|---:|---|---:|---:|---:|---:|---:|---:|
| 100 | Random | 153.300 | 2.839 | 96.740 | 550 | 1,58× | 5,16× |
| 100 | Ascending | 7.880 | 99 | 19.620 | 356 | 0,40× | 0,28× |
| 100 | Descending | 318.880 | 4.950 | 15.920 | 316 | 20,03× | 15,66× |
| 1.000 | Random | 1.641.940 | 256.457 | 115.140 | 8.704 | 14,26× | 29,46× |
| 1.000 | Ascending | 48.720 | 999 | 66.100 | 5.044 | 0,74× | 0,20× |
| 1.000 | Descending | 574.500 | 499.500 | 68.380 | 4.932 | 8,40× | 101,28× |
| 5.000 | Random | 4.735.220 | 6.341.727 | 493.080 | 55.204 | 9,60× | 114,88× |
| 5.000 | Ascending | 11.040 | 4.999 | 251.360 | 32.004 | 0,04× | 0,16× |
| 5.000 | Descending | 4.878.180 | 12.497.500 | 268.760 | 29.805 | 18,15× | 419,31× |
| 10.000 | Random | 10.686.120 | 25.381.241 | 1.486.060 | 120.414 | 7,19× | 210,78× |
| 10.000 | Ascending | 25.080 | 9.999 | 658.960 | 69.008 | 0,04× | 0,14× |
| 10.000 | Descending | 23.860.580 | 49.995.000 | 518.280 | 64.616 | 46,04× | 773,72× |

*(Catatan: Rasio waktu > 1× berarti Merge Sort lebih cepat daripada Insertion Sort; rasio < 1× berarti Insertion Sort lebih cepat.)*

### 2.3 Perbandingan Waktu Eksekusi & Jumlah Perbandingan

1. **Kondisi Random (kasus rata-rata):**
   - Merge Sort selalu lebih cepat dan jauh lebih hemat perbandingan pada seluruh ukuran data.
   - Pada $n = 10.000$, Merge Sort hanya memerlukan **120.414** perbandingan (**1,49 ms**), sedangkan Insertion Sort memerlukan **25.381.241** perbandingan (**10,69 ms**) — sekitar **210,78× lebih sedikit perbandingan** dan **7,19× lebih cepat**.
2. **Kondisi Ascending (kasus terbaik Insertion Sort):**
   - Insertion Sort mengungguli Merge Sort secara konsisten di semua ukuran data karena hanya memeriksa elemen sebelumnya satu kali lalu langsung berhenti (`break`).
   - Pada $n = 10.000$, Insertion Sort hanya melakukan **9.999** perbandingan (**0,025 ms**), sementara Merge Sort tetap membagi dan menggabungkan subarray sehingga memerlukan **69.008** perbandingan (**0,659 ms**) — Insertion Sort sekitar **26× lebih cepat**.
3. **Kondisi Descending (kasus terburuk Insertion Sort):**
   - Performa Insertion Sort merosot drastis karena setiap elemen baru harus digeser melewati seluruh elemen yang sudah terurut sebelumnya.
   - Pada $n = 10.000$, Insertion Sort mencapai **49.995.000** perbandingan (**23,86 ms**), sedangkan Merge Sort hanya **64.616** perbandingan (**0,52 ms**) — Merge Sort **46,04× lebih cepat** dan melakukan **773,72× lebih sedikit perbandingan**.

### 2.4 Pengaruh Ukuran Data ($n$)

- **Insertion Sort (Random & Descending):** Kenaikan ukuran data $10\times$ (dari `1.000` ke `10.000`) meningkatkan jumlah perbandingan sekitar $100\times$ (`256.457 → 25.381.241` ≈ **99,0×** pada Random; `499.500 → 49.995.000` ≈ **100,1×** pada Descending). Pola ini mencerminkan pertumbuhan kuadratik $O(n^2)$.
- **Insertion Sort (Ascending):** Kenaikan $n$ sebesar $10\times$ hanya menaikkan perbandingan tepat $10\times$ (`999 → 9.999`), mencerminkan pertumbuhan linear $O(n)$.
- **Merge Sort (semua kondisi):** Kenaikan $n$ dari `1.000` ke `10.000` ($10\times$) meningkatkan perbandingan sekitar $13\text{–}14\times$ (`8.704 → 120.414` = **13,8×** pada Random; `5.044 → 69.008` = **13,7×** pada Ascending; `4.932 → 64.616` = **13,1×** pada Descending), konsisten dengan rasio teoretis $\frac{10.000 \log_2 10.000}{1.000 \log_2 1.000} \approx \mathbf{13,33\times}$ untuk $O(n \log n)$.

### 2.5 Pengaruh Kondisi Awal Data

- **Insertion Sort sangat sensitif** terhadap urutan awal data: pada $n = 10.000$, rasio perbandingan antara kondisi terbaik (Ascending) dan terburuk (Descending) mencapai **5.000×** (`9.999` vs `49.995.000`).
- **Merge Sort relatif stabil**, namun tetap memiliki perbedaan yang menarik: jumlah perbandingan pada kondisi Ascending (`69.008`) dan Descending (`64.616`) sekitar **43–46% lebih sedikit** daripada Random (`120.414`). Hal ini terjadi karena pada proses `merge()`, ketika data sudah terurut (naik maupun turun), seluruh elemen dari salah satu subarray (`leftArray` atau `rightArray`) habis lebih cepat sehingga loop `while (i < n1 && j < n2)` berhenti dini dan sisa subarray langsung disalin tanpa perbandingan tambahan.

---

## 3. Analisis Perbandingan Algoritma Searching

### 3.1 Visualisasi Searching

![Perbandingan Kinerja Algoritma Searching](../graphs/searching_comparison.png)

### 3.2 Tabel Ringkasan Hasil Eksperimen Searching ($n = 10.000$)

| Posisi Target | Target | Indeks | Linear Search (ns / periksa) | Fibonacci Search (ns / periksa) |
|---|---:|---:|---:|---:|
| Awal | 200.046 | 0 | **300** / **1** | 5.300 / 10 |
| Tengah | 2.594.642 | 5.000 | 43.900 / 5.001 | **1.400** / **14** |
| Akhir | 4.999.531 | 9.999 | 20.720 / 10.000 | **1.840** / **6** |
| Tidak ditemukan | 9.999.999 | -1 | 22.860 / 10.000 | **1.840** / **19** |

### 3.3 Perbandingan Jumlah Pemeriksaan (Seluruh Ukuran Data)

| Ukuran ($n$) | Posisi | Linear Search | Fibonacci Search |
|---:|---|---:|---:|
| 100 | Awal | 1 | 5 |
| 100 | Tengah | 51 | 8 |
| 100 | Akhir | 100 | 3 |
| 100 | Tidak ditemukan | 100 | 10 |
| 1.000 | Awal | 1 | 8 |
| 1.000 | Tengah | 501 | 10 |
| 1.000 | Akhir | 1.000 | 3 |
| 1.000 | Tidak ditemukan | 1.000 | 15 |
| 5.000 | Awal | 1 | 9 |
| 5.000 | Tengah | 2.501 | 13 |
| 5.000 | Akhir | 5.000 | 3 |
| 5.000 | Tidak ditemukan | 5.000 | 18 |
| 10.000 | Awal | 1 | 10 |
| 10.000 | Tengah | 5.001 | 14 |
| 10.000 | Akhir | 10.000 | 6 |
| 10.000 | Tidak ditemukan | 10.000 | 19 |

### 3.4 Perbandingan Waktu Eksekusi, Pengaruh Ukuran Data, & Posisi Target

1. **Linear Search:**
   - Sangat bergantung pada posisi target: **paling cepat di posisi Awal** (1 pemeriksaan, 300 ns pada $n=10.000$), namun meningkat secara linear untuk Tengah (`n/2 + 1` pemeriksaan) dan Akhir / Tidak ditemukan (`n` pemeriksaan).
   - Pertumbuhan dari $n=100$ ke $n=10.000$ ($100\times$) meningkatkan pemeriksaan tepat $100\times$ (`100 → 10.000`).
2. **Fibonacci Search:**
   - Menunjukkan pertumbuhan logaritmik $O(\log n)$ yang sangat efisien dan stabil terhadap ukuran data.
   - Pada $n=10.000$, jumlah pemeriksaan tetap sangat kecil: **10** (Awal), **14** (Tengah), **6** (Akhir), dan **19** (Tidak ditemukan).
   - Untuk target **Tengah**, **Akhir**, dan **Tidak ditemukan**, Fibonacci Search jauh mengungguli Linear Search baik dari jumlah pemeriksaan maupun waktu eksekusi (`1.400–1.840 ns` vs `20.720–43.900 ns` pada $n=10.000$).

---

## 4. Hubungan dengan Kompleksitas Big-O

| Algoritma | Best Case | Average Case | Worst Case | Space Complexity | Bukti dari Eksperimen |
|---|---|---|---|---|---|
| **Insertion Sort** | $O(n)$ | $O(n^2)$ | $O(n^2)$ | $O(1)$ *(implementasi menyalin array: $O(n)$)* | Ascending tepat $n-1$ perbandingan (`99`–`9.999`); Descending tepat $n(n-1)/2$ (`4.950`–`49.995.000`); Random ≈ $\frac{n^2}{4}$ (`25,38 juta` pada $n=10.000$). |
| **Merge Sort** | $O(n \log n)$ | $O(n \log n)$ | $O(n \log n)$ | $O(n)$ | Pada semua kondisi, perbandingan tumbuh selaras $n \log_2 n$ (`13,1×`–`13,8×` saat $n$ naik $10\times$, teori `13,33×`). |
| **Linear Search** | $O(1)$ | $O(n)$ | $O(n)$ | $O(1)$ | Awal = `1` pemeriksaan; Tengah = `n/2 + 1`; Akhir & Tidak ditemukan = `n`. |
| **Fibonacci Search** | $O(1)$ | $O(\log n)$ | $O(\log n)$ | $O(1)$ | Pertumbuhan logaritmik (`10, 15, 18, 19` untuk kasus tidak ditemukan). |

---

## 5. Catatan Anomali Pengukuran Waktu (Penting untuk Pembahasan Laporan)

Berbeda dengan **jumlah perbandingan/pemeriksaan** yang bersifat deterministik dan mengikuti teori secara eksak, **waktu eksekusi dalam nanodetik/milidetik pada JVM** dipengaruhi oleh optimasi *Just-In-Time (JIT) HotSpot*, *garbage collection*, manajemen *cache* CPU, serta penjadwalan OS. Beberapa anomali nyata pada data hasil eksperimen:

1. **Insertion Sort Ascending `n=5.000` (11.040 ns) lebih cepat daripada `n=1.000` (48.720 ns)** dan **Linear Search Akhir `n=5.000` (131.120 ns) lebih lambat daripada `n=10.000` (20.720 ns)**: disebabkan oleh *overhead* kompilasi JIT saat *benchmark* berlangsung dengan hanya 1 kali pemanasan dan 5 pengulangan.
2. **Insertion Sort `n=1.000` Descending (574.500 ns) tampak lebih cepat daripada Random (1.641.940 ns)** meski jumlah perbandingannya lebih besar (`499.500` vs `256.457`): selain efek JIT/GC, pola pergeseran elemen yang selalu `true` pada array Descending memudahkan *branch prediction* CPU dibandingkan pola cabang acak (*random branches*) pada kondisi Random.
3. **Fibonacci Search Awal `n=10.000` melonjak ke 5.300 ns** (bandingkan Tengah `1.400 ns` dan Akhir `1.840 ns`): ini adalah *spike* penjadwalan OS/JVM sesaat pada 1 dari 5 pengulangan yang memengaruhi nilai rata-rata.

> **Catatan Metodologis:** Karena jumlah pengulangan minimal (5×) rentan terhadap *noise* nanodetik JVM, analisis kompleksitas utama sebaiknya bertumpu pada **jumlah perbandingan/pemeriksaan** dan divalidasi silang dengan tren **waktu eksekusi**.

---

## 6. Kesimpulan Utama

1. **Untuk Sorting:**
   - **Merge Sort** unggul jauh untuk data berukuran besar dan acak/terbalik (`7,19×` lebih cepat di Random dan `46,04×` lebih cepat di Descending pada $n=10.000$).
   - **Insertion Sort** tetap sangat efektif jika data **sudah hampir/sepenuhnya terurut** (Ascending) karena bekerja dalam kompleksitas linear $O(n)$ dengan *overhead* minimal.
2. **Untuk Searching (pada data terurut Ascending):**
   - **Linear Search** hanya praktis jika data sangat kecil atau target berada di awal (`1` pemeriksaan); tidak efisien untuk dataset besar (`10.000` pemeriksaan pada kasus Akhir dan Tidak ditemukan).
   - **Fibonacci Search** unggul jauh pada dataset besar untuk target di Tengah, Akhir, maupun Tidak ditemukan karena bekerja dalam kompleksitas logaritmik $O(\log n)$ (`6`–`19` pemeriksaan pada $n=10.000$).
