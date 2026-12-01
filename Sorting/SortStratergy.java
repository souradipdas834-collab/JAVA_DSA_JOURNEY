package Sorting;

public interface SortStratergy {
    // Abstract contract method (implicitly public and abstract)
    void sort(int[] arr);

    default void printArray(String label , int[] arr){
        System.out.println(label+": ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    
}
