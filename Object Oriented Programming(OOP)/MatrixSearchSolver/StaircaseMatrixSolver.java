package MatrixSearchSolver;

public class StaircaseMatrixSolver extends MatrixSearchSolver {
    public StaircaseMatrixSolver(int[][] matrix){
        super(matrix);
    }
    @Override
    public boolean search(int target){
        int[][] matrix = getMatrix();
        int row = 0;
        int col = matrix[0].length - 1;
        while(row < matrix.length && col >= 0){
            if(matrix[row][col] == target) return true;
            else if(matrix[row][col] < target) row++;
            else col--;
        }
        return false;
    }
}
