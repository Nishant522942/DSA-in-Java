import java.util.Arrays;

public class Main {
    static int[][] add(int[][] a, int[][] b) {
        int rows = a.length, cols = a[0].length;
        int[][] result = new int[rows][cols];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++) result[i][j] = a[i][j] + b[i][j];
        return result;
    }
    static int[][] transpose(int[][] a) {
        int[][] result = new int[a[0].length][a.length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < a[0].length; j++) result[j][i] = a[i][j];
        return result;
    }
    static int diagonalSum(int[][] a) {
        int sum = 0;
        for (int i = 0; i < Math.min(a.length, a[0].length); i++) sum += a[i][i];
        return sum;
    }
    public static void main(String[] args) {
        int[][] a = {{1, 2}, {3, 4}}, b = {{5, 6}, {7, 8}};
        System.out.println("Sum: " + Arrays.deepToString(add(a, b)));
        System.out.println("Transpose: " + Arrays.deepToString(transpose(a)));
        System.out.println("Diagonal sum: " + diagonalSum(a));
    }
}
