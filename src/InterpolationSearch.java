public class InterpolationSearch {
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
        int low = 0;
        int high = sortedData.length - 1;
        long comparisons = 0;

        while (low <= high && target >= sortedData[low] && target <= sortedData[high]) {
            // Hindari pembagian dengan nol jika seluruh nilai pada rentang sama
            if (sortedData[high] == sortedData[low]) {
                comparisons++;
                if (sortedData[low] == target) {
                    return new SearchResult(low, comparisons);
                }
                break;
            }

            // Gunakan long untuk mencegah integer overflow saat perkalian
            int pos = low + (int) (((long) (target - sortedData[low]) * (high - low))
                    / (sortedData[high] - sortedData[low]));

            comparisons++;
            if (sortedData[pos] == target) {
                return new SearchResult(pos, comparisons);
            } else if (sortedData[pos] < target) {
                low = pos + 1;
            } else {
                high = pos - 1;
            }
        }

        return new SearchResult(-1, comparisons);
    }
}
