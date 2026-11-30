package MatrixSearchSolver;

public class MatixPolymorphism {
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };
        int target = 7;
        MatrixSearchSolver solver1 = new FlattenedMatrixSolver(matrix);
        MatrixSearchSolver solver2 = new StaircaseMatrixSolver(matrix);
        System.out.println("Searching for " + target + " using FlattenedMatrixSolver: " + solver1.search(target));
        System.out.println("Searching for " + target + " using StaircaseMatrixSolver: " + solver2.search(target));
    }
    
}
