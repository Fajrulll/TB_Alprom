public class MergeSort {
    public static class SortResult {
        public int [] sortedData;
        public long comparisons;

        public SortResult(int[] sortedData, long comparisons) {
            this.sortedData = sortedData;
            this.comparisons = comparisons;
        }
    }

    public static SortResult sort(int[] originalData, boolean ascending){
        int[] data = originalData.clone();
        long[] comparisons = {0};
        
        if(data.length > 1){
            mergeSort(data,0,data.length-1, ascending,comparisons);
        }
        return new SortResult(data, comparisons[0]);
    }

    private static void mergeSort(int[] data, int left, int right, boolean ascending, long[] comparisons){
        if (left<right){
            int mid=left+(right-left)/2;
            mergeSort(data,left,mid,ascending,comparisons);
            mergeSort(data,mid+1,right,ascending,comparisons);
            merge(data,left,mid,right,ascending,comparisons);
        }
    }

    private static void merge(int[] data, int left, int mid, int right, boolean ascending, long[] comparisons){
        int n1=mid-left+1; int n2=right-mid;
        int[] leftArray=new int[n1]; int[] rightArray=new int[n2];

        for(int i=0;i<n1;i++){
            leftArray[i]=data[left+i];
        }
        for(int j=0;j<n2;j++){
            rightArray[j]=data[mid+1+j];
        }
        int i=0, j=0, k=left;
        while(i<n1 && j<n2){
            comparisons[0]++;
            boolean takeLeft;
            if(ascending){
                takeLeft=leftArray[i]<=rightArray[j];
            }else{
                takeLeft=leftArray[i]>=rightArray[j];
            }

            if (takeLeft){
                data[k]=leftArray[i];
                i++;
            }else{
                data[k]=rightArray[j];
                j++;
            }
            k++;
        }
        while(i<n1){
            data[k]=leftArray[i];
            i++;
            k++;
        }
        while(j<n2){
            data[k]=rightArray[j];
            j++;
            k++;
        }
    }
}
