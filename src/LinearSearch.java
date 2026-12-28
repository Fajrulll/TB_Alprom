public class LinearSearch {
    public static class SearchResult {
        public int index;
        public long comparisons;

        public SearchResult(int index, long comparisons) {
            this.index = index;
            this.comparisons = comparisons;
        }
    }

    public static SearchResult search(int[] data, int target) {
        long comparisons = 0;

        for (int i = 0; i < data.length; i++) {
            comparisons++;
            if (data[i] == target) {
                return new SearchResult(i, comparisons);
            }
        }

        return new SearchResult(-1, comparisons);
    }
}
