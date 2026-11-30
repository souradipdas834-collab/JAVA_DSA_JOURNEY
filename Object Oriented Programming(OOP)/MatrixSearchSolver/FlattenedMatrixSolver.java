package MatrixSearchSolver;

public class FlattenedMatrixSolver extends MatrixSearchSolver {
    public FlattenedMatrixSolver(int[][] matrix){
        super(matrix);
    }
    @Override
    public boolean search(int target){
        int[][] matrix = getMatrix();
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
