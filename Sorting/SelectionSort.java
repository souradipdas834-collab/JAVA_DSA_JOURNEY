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
    // public static void main(String[] args) {
    //     int[] arr = {64, 25, 12, 22, 11};
    //     selectionSort(arr);
    //     System.out.println("Sorted array: ");
    //     for(int i=0;i<arr.length;i++){
    //         System.out.print(arr[i] + " ");
    //     }
    // }   

