package Sorting;

public class InsertionSort implements SortStratergy {
    @Override
    public void sort(int[] arr) {
        for(int i=0;i<=arr.length-2;i++){
            for(int j=i+1;j>0;j--){
                if(arr[j]<arr[j-1]){
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                }
                else{
                    break;
                }
            }
        }
    }
}
    // public static void main(String[] args) {
    //     int[] arr = {12, 11, 13, 5, 6};
    //     insertionSort(arr);
    //     System.out.println("Sorted array: ");
    //     for(int i=0;i<arr.length;i++){
    //         System.out.print(arr[i] + " ");
    //     }
    // }    

