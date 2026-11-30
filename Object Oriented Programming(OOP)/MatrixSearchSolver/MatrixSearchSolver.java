package MatrixSearchSolver;

public abstract class MatrixSearchSolver {
    private int[][] matrix;
    public MatrixSearchSolver(int[][] matrix){
        setMatrix(matrix);
    }
    public void setMatrix(int[][] matrix){
        if(matrix == null || matrix.length == 0 || matrix[0].length ==0){
            throw new IllegalArgumentException("Matrix cannot be null or empty");
        }
        this.matrix = matrix;
    }
    protected int[][] getMatrix(){
        return this.matrix;
    }
    // Abstract contract for 2D search algorithm
    public abstract boolean search(int target);
}
