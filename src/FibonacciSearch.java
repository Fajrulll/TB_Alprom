public class FibonacciSearch {
    public static class SearchResult {
        public int index;
        public long comparisons;

        public SearchResult(int index, long comparisons) {
            this.index = index;
            this.comparisons = comparisons;
        }
    }

    // Catatan: sortedData harus sudah terurut Ascending
    public static SearchResult search(int[] sortedData, int target) {
        int n = sortedData.length;
        long comparisons = 0;

        if (n == 0) {
            return new SearchResult(-1, comparisons);
        }

        // Inisialisasi bilangan Fibonacci terkecil yang >= n
        int fibM2 = 0; // F(m-2)
        int fibM1 = 1; // F(m-1)
        int fibM = fibM2 + fibM1; // F(m)

        while (fibM < n) {
            fibM2 = fibM1;
            fibM1 = fibM;
            fibM = fibM2 + fibM1;
        }

        int offset = -1;

        while (fibM > 1) {
            int i = Math.min(offset + fibM2, n - 1);
            comparisons++;

            if (sortedData[i] < target) {
                fibM = fibM1;
                fibM1 = fibM2;
                fibM2 = fibM - fibM1;
                offset = i;
            } else if (sortedData[i] > target) {
                fibM = fibM2;
                fibM1 = fibM1 - fibM2;
                fibM2 = fibM - fibM1;
            } else {
                return new SearchResult(i, comparisons);
            }
        }

        // Periksa elemen terakhir yang tersisa
        if (fibM1 == 1 && offset + 1 < n) {
            comparisons++;
            if (sortedData[offset + 1] == target) {
                return new SearchResult(offset + 1, comparisons);
            }
        }

        return new SearchResult(-1, comparisons);
    }
}
