package Sorting.problems;
public class LC268_MissingNumber {
    public int missingNumber(int[] nums) {
        int i=0;        
        while(i<nums.length) {
            int correctIndex = nums[i];
            if(nums[i] < nums.length && nums[i] != nums[correctIndex]) {
                int temp = nums[i];
                nums[i]=nums[correctIndex];
                nums[correctIndex] = temp;
            }
            else{
                i++;
            }
        }
        for (int index=0;index<nums.length;index++) {
            if(nums[index] != index) {
                return index;
            }
        }
        return nums.length;
    }
}
