package Sorting.problems;

import java.util.ArrayList;
import java.util.List;

import Sorting.CyclicSort;

public class LC448_FindAllNumbersDisappearedInAnArray {
    static List<Integer> findDisappearedNumbers(int[] arr){
        ArrayList<Integer> list = new ArrayList<>();
        CyclicSort cyclicsort = new CyclicSort();
        cyclicsort.sort(arr);
        for (int index = 0; index < arr.length; index++) {
            if (arr[index] != index+1) {
                list.add(index+1);
            }
        }
        return list;
    }
}

    

