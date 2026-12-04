package Sorting;

public class SelectionSort implements SortStratergy {
    @Override
    public void sort(int[] arr) {
        int n = arr.length;
        for(int i=0 ; i<n-1 ; i++){
            int max = arr[0];
            int maxIndex = 0;
            for(int j=0 ; j < n-i ; j++){
                if(arr[j]>max){
                    max = arr[j];
                    maxIndex = j;
                }
            }
            int temp = arr[n-1-i];
            arr[n-1-i] = max;
            arr[maxIndex] = temp;    
        }
    }
}
    

