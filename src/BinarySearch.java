public class BinarySearch {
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
        int left = 0;
        int right = sortedData.length - 1;
        long comparisons = 0;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            comparisons++;

            if (sortedData[mid] == target) {
                return new SearchResult(mid, comparisons);
            } else if (sortedData[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return new SearchResult(-1, comparisons);
    }
}
