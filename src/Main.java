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
        System.out.println("   SISTEM SORTING RESERVASI HOTEL");
        System.out.println("================================");
        System.out.println("Jumlah data: " + originalData.length);

        System.out.println("\n=== PILIH ALGORITMA SORTING ===");
        System.out.println("1. Insertion Sort");
        System.out.println("2. Merge Sort");
        System.out.print("Masukkan pilihan: ");

        int pilihanAlgo = scanner.nextInt();

        if (pilihanAlgo != 1 && pilihanAlgo != 2) {
            System.out.println("Pilihan algoritma tidak valid.");
            scanner.close();
            return;
        }

        System.out.println("\n=== PILIH URUTAN ===");
        System.out.println("1. Ascending (Terkecil -> Terbesar)");
        System.out.println("2. Descending (Terbesar -> Terkecil)");
        System.out.print("Masukkan pilihan (1/2): ");

        int pilihanUrutan = scanner.nextInt();

        if (pilihanUrutan != 1 && pilihanUrutan != 2) {
            System.out.println("Pilihan urutan tidak valid.");
            scanner.close();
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

        scanner.close();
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
