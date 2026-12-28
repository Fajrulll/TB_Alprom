import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class SearchingExperiment {
    private static final String INPUT_FILE = "results/reservasi_hotel_10000.csv";
    private static final String OUTPUT_FILE = "results/searching_results.csv";
    private static final int[] SIZES = { 100, 1000, 5000, 10000 };
    private static final int REPETITIONS = 5;
    private static final int TARGET_NOT_FOUND = 9999999;

    public static void main(String[] args) {
        int[] originalData = readCSV(INPUT_FILE);
        if (originalData.length == 0) {
            System.out.println("Dataset tidak ditemukan atau kosong.");
            return;
        }

        System.out.println("====================================================");
        System.out.println("              EKSPERIMEN SEARCHING");
        System.out.println("====================================================");
        System.out.println("Jumlah data: " + originalData.length);
        System.out.println("Pengulangan: " + REPETITIONS);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OUTPUT_FILE))) {
            writer.write("Algoritma,Ukuran,Posisi Target,Target,Indeks,Rata-rata Waktu (ns),Rata-rata Pemeriksaan");
            writer.newLine();

            for (int size : SIZES) {
                if (size > originalData.length) {
                    System.out.println("Ukuran data " + size + " tidak tersedia.");
                    continue;
                }

                // Ambil subset lalu urutkan ASC agar semua algoritma memakai array & target identik
                int[] subset = copyData(originalData, size);
                int[] sortedData = MergeSort.sort(subset, true).sortedData;

                String[] positions = { "Awal", "Tengah", "Akhir", "Tidak ditemukan" };
                int[] targets = {
                    sortedData[0],
                    sortedData[size / 2],
                    sortedData[size - 1],
                    TARGET_NOT_FOUND
                };

                for (int p = 0; p < positions.length; p++) {
                    String pos = positions[p];
                    int target = targets[p];

                    runScenario(writer, "LinearSearch", size, pos, sortedData, target, 1);
                    runScenario(writer, "BinarySearch", size, pos, sortedData, target, 2);
                    runScenario(writer, "InterpolationSearch", size, pos, sortedData, target, 3);
                    runScenario(writer, "FibonacciSearch", size, pos, sortedData, target, 4);
                }
            }

            System.out.println("\nEksperimen selesai.");
            System.out.println("Hasil disimpan di: " + OUTPUT_FILE);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan hasil: " + e.getMessage());
        }
    }

    private static void runScenario(
            BufferedWriter writer,
            String algorithm,
            int size,
            String position,
            int[] sortedData,
            int target,
            int algorithmChoice) throws IOException {

        // Pemanasan JVM, tidak dimasukkan ke hasil pengukuran
        executeSearch(sortedData, target, algorithmChoice);

        long totalTime = 0;
        long totalComparisons = 0;
        int foundIndex = -1;

        for (int rep = 0; rep < REPETITIONS; rep++) {
            long startTime = System.nanoTime();
            long comparisons;

            switch (algorithmChoice) {
                case 1: {
                    LinearSearch.SearchResult r = LinearSearch.search(sortedData, target);
                    foundIndex = r.index;
                    comparisons = r.comparisons;
                    break;
                }
                case 2: {
                    BinarySearch.SearchResult r = BinarySearch.search(sortedData, target);
                    foundIndex = r.index;
                    comparisons = r.comparisons;
                    break;
                }
                case 3: {
                    InterpolationSearch.SearchResult r = InterpolationSearch.search(sortedData, target);
                    foundIndex = r.index;
                    comparisons = r.comparisons;
                    break;
                }
                default: {
                    FibonacciSearch.SearchResult r = FibonacciSearch.search(sortedData, target);
                    foundIndex = r.index;
                    comparisons = r.comparisons;
                    break;
                }
            }

            long endTime = System.nanoTime();
            totalTime += (endTime - startTime);
            totalComparisons += comparisons;
        }

        double averageTime = (double) totalTime / REPETITIONS;
        double averageComparisons = (double) totalComparisons / REPETITIONS;

        System.out.printf(
            "%-20s | %5d | %-15s | %7d | %5d | %10.2f ns | %8.2f%n",
            algorithm, size, position, target, foundIndex, averageTime, averageComparisons
        );

        writer.write(
            algorithm + "," +
            size + "," +
            position + "," +
            target + "," +
            foundIndex + "," +
            averageTime + "," +
            averageComparisons
        );
        writer.newLine();
        writer.flush();
    }

    private static void executeSearch(int[] data, int target, int algorithmChoice) {
        switch (algorithmChoice) {
            case 1:
                LinearSearch.search(data, target);
                break;
            case 2:
                BinarySearch.search(data, target);
                break;
            case 3:
                InterpolationSearch.search(data, target);
                break;
            default:
                FibonacciSearch.search(data, target);
                break;
        }
    }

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
            System.out.println("Gagal membaca CSV: " + e.getMessage());
            return new int[0];
        }

        int[] data = new int[values.size()];
        for (int i = 0; i < values.size(); i++) {
            data[i] = values.get(i);
        }
        return data;
    }

    private static int[] copyData(int[] source, int size) {
        int[] result = new int[size];
        System.arraycopy(source, 0, result, 0, size);
        return result;
    }
}
