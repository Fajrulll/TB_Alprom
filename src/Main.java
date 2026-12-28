import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String pathFile = "results/reservasi_hotel_10000.csv";

        int[] originalData = bacaCSV(pathFile); // Membaca data dari CSV

        if (originalData.length == 0) {
            System.out.println("Data kosong atau file tidak ditemukan.");
            scanner.close();
            return;
        }

        System.out.println("================================");
        System.out.println("   SISTEM SORTING & SEARCHING");
        System.out.println("        RESERVASI HOTEL");
        System.out.println("================================");
        System.out.println("Jumlah data: " + originalData.length);

        System.out.println("\n=== PILIH MENU UTAMA ===");
        System.out.println("1. Sorting");
        System.out.println("2. Searching");
        System.out.print("Masukkan pilihan (1/2): ");

        int pilihanMenu = scanner.nextInt();

        if (pilihanMenu == 1) {
            jalankanSorting(scanner, originalData);
        } else if (pilihanMenu == 2) {
            jalankanSearching(scanner, originalData);
        } else {
            System.out.println("Pilihan menu tidak valid.");
        }

        scanner.close();
    }

    private static void jalankanSorting(Scanner scanner, int[] originalData) {
        System.out.println("\n=== PILIH ALGORITMA SORTING ===");
        System.out.println("1. Insertion Sort");
        System.out.println("2. Merge Sort");
        System.out.print("Masukkan pilihan: ");

        int pilihanAlgo = scanner.nextInt();

        if (pilihanAlgo != 1 && pilihanAlgo != 2) {
            System.out.println("Pilihan algoritma tidak valid.");
            return;
        }

        System.out.println("\n=== PILIH URUTAN ===");
        System.out.println("1. Ascending (Terkecil -> Terbesar)");
        System.out.println("2. Descending (Terbesar -> Terkecil)");
        System.out.print("Masukkan pilihan (1/2): ");

        int pilihanUrutan = scanner.nextInt();

        if (pilihanUrutan != 1 && pilihanUrutan != 2) {
            System.out.println("Pilihan urutan tidak valid.");
            return;
        }

        boolean ascending = pilihanUrutan == 1;
        int[] sortedData;
        long comparisons;

        // Mengukur waktu mulai
        long startTime = System.nanoTime();
        // Eksekusi algoritma berdasarkan pilihan
        if (pilihanAlgo == 1) {
            InsertionSort.SortResult result = InsertionSort.sort(originalData, ascending);
            sortedData = result.sortedData;
            comparisons = result.comparisons;
        } else {
            MergeSort.SortResult result = MergeSort.sort(originalData, ascending);
            sortedData = result.sortedData;
            comparisons = result.comparisons;
        }
        // Mengukur waktu selesai
        long endTime = System.nanoTime();
        // Menghitung durasi eksekusi
        long executionTime = endTime - startTime;
        double executionTimeMs = executionTime / 1_000_000.0;

        // Menampilkan hasil
        String namaAlgoritma = pilihanAlgo == 1 ? "Insertion Sort" : "Merge Sort";

        System.out.println("\n================================");
        System.out.println("          HASIL SORTING");
        System.out.println("================================");
        System.out.println("Algoritma : " + namaAlgoritma);
        System.out.println("Urutan    : " + (ascending ? "Ascending (ASC)" : "Descending (DESC)"));
        printData(sortedData);
        System.out.println("\nJumlah perbandingan: " + comparisons);
        System.out.println("Waktu eksekusi: " + executionTime + " ns");
        System.out.println("Waktu eksekusi: " + executionTimeMs + " ms");
    }

    private static void jalankanSearching(Scanner scanner, int[] originalData) {
        System.out.println("\n=== PILIH ALGORITMA SEARCHING ===");
        System.out.println("1. Linear Search (Data Asli)");
        System.out.println("2. Binary Search (Data Terurut ASC)");
        System.out.println("3. Interpolation Search (Data Terurut ASC)");
        System.out.println("4. Fibonacci Search (Data Terurut ASC)");
        System.out.print("Masukkan pilihan (1-4): ");

        int pilihanAlgo = scanner.nextInt();

        if (pilihanAlgo < 1 || pilihanAlgo > 4) {
            System.out.println("Pilihan algoritma tidak valid.");
            return;
        }

        System.out.print("Masukkan nilai total_harga yang dicari: ");
        int target = scanner.nextInt();

        // Siapkan data terurut ASC di luar pengukuran waktu untuk algoritma terurut
        int[] dataUntukCari = originalData;
        if (pilihanAlgo != 1) {
            dataUntukCari = MergeSort.sort(originalData, true).sortedData;
        }

        int indexDitemukan = -1;
        long comparisons = 0;
        String namaAlgoritma;

        long startTime = System.nanoTime();
        if (pilihanAlgo == 1) {
            LinearSearch.SearchResult result = LinearSearch.search(dataUntukCari, target);
            indexDitemukan = result.index;
            comparisons = result.comparisons;
            namaAlgoritma = "Linear Search";
        } else if (pilihanAlgo == 2) {
            BinarySearch.SearchResult result = BinarySearch.search(dataUntukCari, target);
            indexDitemukan = result.index;
            comparisons = result.comparisons;
            namaAlgoritma = "Binary Search";
        } else if (pilihanAlgo == 3) {
            InterpolationSearch.SearchResult result = InterpolationSearch.search(dataUntukCari, target);
            indexDitemukan = result.index;
            comparisons = result.comparisons;
            namaAlgoritma = "Interpolation Search";
        } else {
            FibonacciSearch.SearchResult result = FibonacciSearch.search(dataUntukCari, target);
            indexDitemukan = result.index;
            comparisons = result.comparisons;
            namaAlgoritma = "Fibonacci Search";
        }
        long endTime = System.nanoTime();

        long executionTime = endTime - startTime;
        double executionTimeMs = executionTime / 1_000_000.0;

        System.out.println("\n================================");
        System.out.println("         HASIL SEARCHING");
        System.out.println("================================");
        System.out.println("Algoritma : " + namaAlgoritma);
        System.out.println("Target    : " + target);
        if (indexDitemukan != -1) {
            System.out.println("Status    : Ditemukan pada indeks " + indexDitemukan);
        } else {
            System.out.println("Status    : Tidak ditemukan");
        }
        System.out.println("Jumlah pemeriksaan: " + comparisons);
        System.out.println("Waktu eksekusi: " + executionTime + " ns");
        System.out.println("Waktu eksekusi: " + executionTimeMs + " ms");
    }

    // Membaca CSV dan mengambil kolom total_harga
    public static int[] bacaCSV(String pathFile) {
        int[] data = new int[10000];
        int jumlahData = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(pathFile))) {
            String line;
            boolean isHeader = true;

            while ((line = br.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    continue;
                }
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] kolom = line.split(",");
                int totalHarga = Integer.parseInt(kolom[1].trim());
                data[jumlahData] = totalHarga;
                jumlahData++;
            }

        } catch (IOException e) {
            System.out.println("Gagal membaca file: " + e.getMessage());
            return new int[0];

        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Format data CSV tidak valid: " + e.getMessage());
            return new int[0];
        }

        // Menyesuaikan ukuran array dengan jumlah data yang terbaca
        int[] hasil = new int[jumlahData];
        System.arraycopy(data, 0, hasil, 0, jumlahData);
        return hasil;
    }

    public static void printData(int[] data) {
        System.out.println("\n10 Data Pertama:");
        System.out.println("-------------------------");
        int batas = Math.min(10, data.length);

        for (int i = 0; i < batas; i++) {
            System.out.println((i + 1) + ". " + data[i]);
        }
    }
}
