package Sorting;
import java.util.Arrays;
public class SortRunner {
    public static void executeSort(SortStratergy stratergy, int[] original, String name) {
        int[] copy = Arrays.copyOf(original, original.length);
        stratergy.sort(copy);
        stratergy.printArray(name, copy);
    }
    public static void main(String[] args) {
        int[] data = {64, 34, 25, 12, 22, 11, 90};
        executeSort(new BubbleSort(), data, "Bubble Sort");
        executeSort(new InsertionSort(), data, "Insertion Sort");
        executeSort(new SelectionSort(), data, "Selection Sort");
        executeSort(new CyclicSort(), new int[]{4, 2, 3, 5, 1}, "Cyclic Sort");
    }   
}
