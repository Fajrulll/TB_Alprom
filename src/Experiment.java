import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Experiment {
    private static final String INPUT_FILE = "results/reservasi_hotel_10000.csv";
    private static final String OUTPUT_FILE = "results/sorting_results.csv";
    private static final int[] SIZES = { 100, 1000, 5000, 10000};
    private static final int REPETITIONS = 5;

    public static void main(String[] args) {
        int[] originalData = readCSV(INPUT_FILE);
        if (originalData.length == 0) {
            System.out.println("Dataset tidak ditemukan atau kosong.");
            return;
        }

        System.out.println("======================================");
        System.out.println("       EKSPERIMEN SORTING");
        System.out.println("======================================");
        System.out.println("Jumlah data: " + originalData.length);
        System.out.println("Pengulangan: " + REPETITIONS);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OUTPUT_FILE))) {
            writer.write(  "Algoritma,Ukuran,Kondisi,Rata-rata Waktu (ns),Rata-rata Perbandingan" );
            writer.newLine();
            for (int size : SIZES) {
                if (size > originalData.length) {
                    System.out.println(
                        "Ukuran data " + size + " tidak tersedia."
                    );
                    continue;
                }
                // Mengambil subset dari data asli
                int[] randomData = copyData(originalData, size);

                // Menyiapkan kondisi Ascending
                int[] ascendingData = MergeSort.sort(randomData, true).sortedData;

                // Menyiapkan kondisi Descending
                int[] descendingData =  reverse(ascendingData);

                // Menjalankan semua kondisi
                runCondition(writer, "Insertion", size,  "Random", randomData, 1);
                runCondition(writer, "Insertion", size, "Ascending", ascendingData, 1);
                runCondition(writer, "Insertion", size,  "Descending", descendingData, 1);
                runCondition(writer, "MergeSort", size, "Random", randomData, 2);
                runCondition(writer, "MergeSort", size, "Ascending", ascendingData, 2);
                runCondition(writer, "MergeSort", size, "Descending", descendingData, 2);
            }
            System.out.println("\nEksperimen selesai.");
            System.out.println("Hasil disimpan di: " + OUTPUT_FILE);

        } catch (IOException e) {
            System.out.println(
                "Gagal menyimpan hasil: " + e.getMessage()
            );
        }
    }

    // Menjalankan satu skenario eksperimen
    private static void runCondition(BufferedWriter writer, String algorithm, int size, String condition, int[] inputData, int algorithmChoice) throws IOException {
        long totalTime = 0;
        long totalComparisons = 0;

        // Pemanasan JVM, tidak dimasukkan ke hasil
        if (algorithmChoice == 1) {
            InsertionSort.sort(inputData, true);
        } else {
            MergeSort.sort(inputData, true);
        }

        for (int repetition = 0;
                repetition < REPETITIONS;
                repetition++) {

            long startTime = System.nanoTime();
            long comparisons;
            if (algorithmChoice == 1) {
                InsertionSort.SortResult result = InsertionSort.sort(inputData, true);
                comparisons = result.comparisons;
            } else {
                MergeSort.SortResult result = MergeSort.sort(inputData, true);
                comparisons = result.comparisons;
            }

            long endTime = System.nanoTime();
            long executionTime = endTime - startTime;
            totalTime += executionTime;
            totalComparisons += comparisons;
        }

        double averageTime = (double) totalTime / REPETITIONS;

        double averageComparisons = (double) totalComparisons / REPETITIONS;

        // Menampilkan hasil ke terminal
        System.out.printf(
            "%-12s | %5d | %-10s | %.2f ns | %.2f%n",
            algorithm,
            size,
            condition,
            averageTime,
            averageComparisons
        );

        // Menyimpan hasil ke CSV
        writer.write(
            algorithm + "," +
            size + "," +
            condition + "," +
            averageTime + "," +
            averageComparisons
        );

        writer.newLine();
        writer.flush();
    }

    // Membaca dataset CSV
    private static int[] readCSV(String path) {
        List<Integer> values = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            boolean header = true;
            while ((line = reader.readLine()) != null) {
                if (header) {
                    header = false;
                    continue;
                }
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] columns = line.split(",");
                values.add(Integer.parseInt(columns[1].trim()));
            }

        } catch (IOException | NumberFormatException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Gagal membaca CSV: " + e.getMessage()
            );
            return new int[0];
        }
        int[] data = new int[values.size()];
        for (int i = 0; i < values.size(); i++) { data[i] = values.get(i); } return data;
    }

    // Mengambil sejumlah data pertama
    private static int[] copyData(int[] source, int size) {
        int[] result = new int[size];
        System.arraycopy(source, 0, result, 0, size);
        return result;
    }

    // Membalik array untuk menghasilkan kondisi Descending
    private static int[] reverse(int[] source) {
        int[] result = new int[source.length];
        for (int i = 0; i < source.length; i++) {
            result[i] = source[source.length - 1 - i];
        }
        return result;
    }
}