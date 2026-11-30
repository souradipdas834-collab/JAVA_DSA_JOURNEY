class Solution_1 {
    // Staircase search approach: TIME COMPLEXITY: O(m+n) , SPACE COMPLEXITY: O(1)
    public static int countNegatives(int[][] grid) {
        int row = 0;
        int col = grid[0].length-1;
        int count=0;
        while(row < grid.length && col >=0){
            if(grid[row][col] < 0) {
                count = count+grid.length - row;
                col--;
            }
            else{
                row++;
            }
        }
        return count;
    }
}

class Solution_2 {
    // Binary search approach: TIME COMPLEXITY: O(m*log(n)) , SPACE COMPLEXITY: O(1)
    public int countNegatives(int[][] grid) {
        int row = 0;
        int col = 0;
        int count=0;
        while(row < grid.length){
            if(grid[row][col] < 0) {
                count = count+grid[0].length;
                row++;
            }
            else{
                int start = row*grid[0].length;
                int end = start+grid[0].length-1;
                int temp = end+1;
                while(start < end){
                    int mid=start+(end-start)/2;
                    if(grid[mid/grid[0].length][mid%grid[0].length] >= 0){
                        start=mid+1;
                    }
                    else {
                        end=mid;
                    }
                }
                if(grid[end/grid[0].length][end%grid[0].length] < 0){
                    count = count+temp - end;
                }
                row++;
            }
        }
        return count;   
    }  
}
