public class InsertionSort {
    public static class SortResult {
        public int[] sortedData;
        public long comparisons;

        public SortResult(int[] sortedData, long comparisons) {
            this.sortedData = sortedData;
            this.comparisons = comparisons;
        }
    }

    public static SortResult sort(int[] originalData, boolean ascending) {
        int[] data = originalData.clone(); // Salin array agar data asli 
        long comparisons = 0;

        for (int i=1;i<data.length;i++) {
            int key=data[i];
            int j=i-1;
            while (j >= 0) {
                comparisons++;
                boolean shouldShift;
                if (ascending) {
                    shouldShift = data[j] > key;
                } else {
                    shouldShift = data[j] < key;
                }
                if (shouldShift) {
                    data[j+1] = data[j];
                    j--;
                } else {
                    break;
                }
            }
            data[j+1] = key;
        }
        return new SortResult(data, comparisons);
    }
}
