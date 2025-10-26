package MatrixProcessing;

import java.util.Scanner;

public class MatrixProcessing {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1. Add matrices");
            System.out.println("2. Multiply matrix by a constant");
            System.out.println("3. Multiply matrices");
            System.out.println("4. Transpose matrix");
            System.out.println("5. Calculate a determinant");
            System.out.println("6. Inverse matrix");
            System.out.println("0. Exit");
            System.out.print("Your choice: > ");
            int choice = sc.nextInt();

            if (choice == 0) break;

            switch (choice) {
                case 1 -> addMatrices(sc);
                case 2 -> multiplyByConstant(sc);
                case 3 -> multiplyMatrices(sc);
                case 4 -> transposeMatrix(sc);
                case 5 -> calculateDeterminant(sc);
                case 6 -> inverseMatrix(sc);
                default -> System.out.println("Invalid option.");
            }
        }

        sc.close();
    }

    // ================== Додавання матриць ==================
    public static void addMatrices(Scanner sc) {
        System.out.print("Enter size of first matrix: > ");
        int n1 = sc.nextInt();
        int m1 = sc.nextInt();
        double[][] A = readMatrix(sc, n1, m1, "Enter first matrix:");

        System.out.print("Enter size of second matrix: > ");
        int n2 = sc.nextInt();
        int m2 = sc.nextInt();
        double[][] B = readMatrix(sc, n2, m2, "Enter second matrix:");

        if (n1 != n2 || m1 != m2) {
            System.out.println("The operation cannot be performed.");
            return;
        }

        double[][] C = new double[n1][m1];
        for (int i = 0; i < n1; i++)
            for (int j = 0; j < m1; j++)
                C[i][j] = A[i][j] + B[i][j];

        System.out.println("The result is:");
        printMatrix(C);
    }

    // ================== Множення на константу ==================
    public static void multiplyByConstant(Scanner sc) {
        System.out.print("Enter size of matrix: > ");
        int n = sc.nextInt();
        int m = sc.nextInt();
        double[][] A = readMatrix(sc, n, m, "Enter matrix:");

        System.out.print("Enter constant: > ");
        double k = sc.nextDouble();

        double[][] C = new double[n][m];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                C[i][j] = A[i][j] * k;

        System.out.println("The result is:");
        printMatrix(C);
    }

    // ================== Множення матриць ==================
    public static void multiplyMatrices(Scanner sc) {
        System.out.print("Enter size of first matrix: > ");
        int n1 = sc.nextInt();
        int m1 = sc.nextInt();
        double[][] A = readMatrix(sc, n1, m1, "Enter first matrix:");

        System.out.print("Enter size of second matrix: > ");
        int n2 = sc.nextInt();
        int m2 = sc.nextInt();
        double[][] B = readMatrix(sc, n2, m2, "Enter second matrix:");

        if (m1 != n2) {
            System.out.println("The operation cannot be performed.");
            return;
        }

        double[][] C = new double[n1][m2];
        for (int i = 0; i < n1; i++)
            for (int j = 0; j < m2; j++)
                for (int k = 0; k < m1; k++)
                    C[i][j] += A[i][k] * B[k][j];

        System.out.println("The result is:");
        printMatrix(C);
    }

    // ================== Транспонування ==================
    public static void transposeMatrix(Scanner sc) {
        System.out.println("1. Main diagonal");
        System.out.println("2. Side diagonal");
        System.out.println("3. Vertical line");
        System.out.println("4. Horizontal line");
        System.out.print("Your choice: > ");
        int option = sc.nextInt();

        System.out.print("Enter matrix size: > ");
        int n = sc.nextInt();
        int m = sc.nextInt();
        double[][] A = readMatrix(sc, n, m, "Enter matrix:");

        double[][] C;
        switch (option) {
            case 1 -> { // головна діагональ
                C = new double[m][n];
                for (int i = 0; i < n; i++)
                    for (int j = 0; j < m; j++)
                        C[j][i] = A[i][j];
            }
            case 2 -> { // побічна діагональ
                C = new double[m][n];
                for (int i = 0; i < n; i++)
                    for (int j = 0; j < m; j++)
                        C[m - 1 - j][n - 1 - i] = A[i][j];
            }
            case 3 -> { // вертикальна лінія
                C = new double[n][m];
                for (int i = 0; i < n; i++)
                    for (int j = 0; j < m; j++)
                        C[i][m - 1 - j] = A[i][j];
            }
            case 4 -> { // горизонтальна лінія
                C = new double[n][m];
                for (int i = 0; i < n; i++)
                    for (int j = 0; j < m; j++)
                        C[n - 1 - i][j] = A[i][j];
            }
            default -> {
                System.out.println("Invalid option.");
                return;
            }
        }

        System.out.println("The result is:");
        printMatrix(C);
    }

    // ================== Визначник ==================
    public static void calculateDeterminant(Scanner sc) {
        System.out.print("Enter matrix size: > ");
        int n = sc.nextInt();
        int m = sc.nextInt();

        if (n != m) {
            System.out.println("The operation cannot be performed.");
            return;
        }

        double[][] matrix = readMatrix(sc, n, n, "Enter matrix:");
        double det = determinant(matrix);

        if (det == (long) det) System.out.println((long) det);
        else System.out.println(det);
    }

    public static double determinant(double[][] matrix) {
        int n = matrix.length;
        if (n == 1) return matrix[0][0];
        if (n == 2) return matrix[0][0]*matrix[1][1] - matrix[0][1]*matrix[1][0];

        double det = 0.0;
        for (int col = 0; col < n; col++) {
            double[][] subMatrix = new double[n-1][n-1];
            for (int i = 1; i < n; i++) {
                int subCol = 0;
                for (int j = 0; j < n; j++) {
                    if (j == col) continue;
                    subMatrix[i-1][subCol++] = matrix[i][j];
                }
            }
            det += Math.pow(-1, col) * matrix[0][col] * determinant(subMatrix);
        }
        return det;
    }

    // ================== Зворотна матриця ==================
    public static void inverseMatrix(Scanner sc) {
        System.out.print("Enter matrix size: > ");
        int n = sc.nextInt();
        int m = sc.nextInt();

        if (n != m) {
            System.out.println("The operation cannot be performed.");
            return;
        }

        double[][] matrix = readMatrix(sc, n, n, "Enter matrix:");
        double det = determinant(matrix);
        if (det == 0) {
            System.out.println("The operation cannot be performed.");
            return;
        }

        double[][] adj = adjugate(matrix);
        double[][] inverse = new double[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                inverse[i][j] = adj[i][j] / det;

        System.out.println("The result is:");
        printMatrix(inverse);
    }

    public static double[][] cofactor(double[][] matrix) {
        int n = matrix.length;
        double[][] cofactor = new double[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) {
                double[][] subMatrix = new double[n-1][n-1];
                int r = 0;
                for (int row = 0; row < n; row++) {
                    if (row == i) continue;
                    int c = 0;
                    for (int col = 0; col < n; col++) {
                        if (col == j) continue;
                        subMatrix[r][c++] = matrix[row][col];
                    }
                    r++;
                }
                cofactor[i][j] = Math.pow(-1, i + j) * determinant(subMatrix);
            }
        return cofactor;
    }

    public static double[][] adjugate(double[][] matrix) {
        double[][] cofactorMatrix = cofactor(matrix);
        int n = matrix.length;
        double[][] adj = new double[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                adj[i][j] = cofactorMatrix[j][i]; // транспонування
        return adj;
    }

    // ================== Утиліти ==================
    public static double[][] readMatrix(Scanner sc, int n, int m, String message) {
        System.out.println(message);
        double[][] matrix = new double[n][m];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                matrix[i][j] = sc.nextDouble();
        return matrix;
    }
    public static void printMatrix(double[][] matrix) {
        for (double[] row : matrix) {
            for (double val : row) {
                if (val == (long) val) System.out.print((long) val + " ");
                else System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}
