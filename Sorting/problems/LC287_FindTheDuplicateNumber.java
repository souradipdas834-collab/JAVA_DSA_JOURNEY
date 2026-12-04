package Sorting.problems;

import Sorting.CyclicSort;

public class LC287_FindTheDuplicateNumber {
    public static int findDuplicate(int[] nums) {
        CyclicSort cyclicsort = new CyclicSort();
        cyclicsort.sort(nums);
        for (int j=0;j<nums.length;j++) {
            if(nums[j] != j+1) {
                return nums[j];
            }
        }
        return nums.length;
    }
}
