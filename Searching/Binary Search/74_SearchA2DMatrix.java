class Solution {
    // Binary search approach: TIME COMPLEXITY: O(log(m*n)) , SPACE COMPLEXITY: O(1)
    public boolean searchMatrix(int[][] matrix, int target) {
        int low=0;
        int high=(matrix[0].length * matrix.length) - 1;
        int n = matrix[0].length; 
        while(low <= high){
            int mid = low+(high-low)/2;
            if(matrix[mid / n][mid % n] == target) return true;
            else if( matrix[mid / n][mid % n] < target) low = mid+1;
            else high = mid-1;
        }
        return false;   
    }
}
