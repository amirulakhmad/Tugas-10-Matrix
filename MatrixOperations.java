import java.util.Scanner;

public class MatrixOperations {
    private int[][] matrix;
    private int rows, cols;

    public MatrixOperations(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.matrix = new int[rows][cols];
    }

    public void inputMatrix(Scanner sc) {
        System.out.println("Masukkan elemen matriks (" + rows + " x " + cols + "):");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Elemen [" + i + "][" + j + "]: ");
                matrix[i][j] = sc.nextInt();
            }
        }
    }

    public void displayMatrix() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }

    // 1-a. Sort the matrix row-wise
    public void sortRowWise() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols - 1; j++) {
                for (int k = 0; k < cols - j - 1; k++) {
                    if (matrix[i][k] > matrix[i][k + 1]) {
                        int temp = matrix[i][k];
                        matrix[i][k] = matrix[i][k + 1];
                        matrix[i][k + 1] = temp;
                    }
                }
            }
        }
        System.out.println("\n=== Matriks setelah sorting row-wise ===");
        displayMatrix();
    }

    // 1-b. Sort the matrix column-wise
    public void sortColumnWise() {
        for (int j = 0; j < cols; j++) {
            for (int i = 0; i < rows - 1; i++) {
                for (int k = 0; k < rows - i - 1; k++) {
                    if (matrix[k][j] > matrix[k + 1][j]) {
                        int temp = matrix[k][j];
                        matrix[k][j] = matrix[k + 1][j];
                        matrix[k + 1][j] = temp;
                    }
                }
            }
        }
        System.out.println("\n=== Matriks setelah sorting column-wise ===");
        displayMatrix();
    }

    // 2-a. Rotate Matrix Clockwise by 1
    public void rotateClockwiseBy1() {
        if (rows == 0 || cols == 0) return;
        
        int top = 0, bottom = rows - 1;
        int left = 0, right = cols - 1;
        
        while (top < bottom && left < right) {
            int prev = matrix[top + 1][left];
            
            for (int i = left; i <= right; i++) {
                int curr = matrix[top][i];
                matrix[top][i] = prev;
                prev = curr;
            }
            top++;
            
            for (int i = top; i <= bottom; i++) {
                int curr = matrix[i][right];
                matrix[i][right] = prev;
                prev = curr;
            }
            right--;
            
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    int curr = matrix[bottom][i];
                    matrix[bottom][i] = prev;
                    prev = curr;
                }
                bottom--;
            }
            
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    int curr = matrix[i][left];
                    matrix[i][left] = prev;
                    prev = curr;
                }
                left++;
            }
        }
        
        System.out.println("\n=== Matriks setelah rotasi clockwise 1 langkah ===");
        displayMatrix();
    }

    // 2-b. Rotate Matrix Counter-Clockwise by 1
    public void rotateCounterClockwiseBy1() {
        for (int i = 0; i < 3; i++) {
            rotateClockwiseBy1();
        }
        System.out.println("\n=== Matriks setelah rotasi counter-clockwise 1 langkah ===");
        displayMatrix();
    }

    // 2-c. Rotate a matrix by 90
    public void rotateBy90() {
        int[][] rotated = new int[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                rotated[j][rows - 1 - i] = matrix[i][j];
            }
        }
        matrix = rotated;
        int temp = rows;
        rows = cols;
        cols = temp;
        System.out.println("\n=== Matriks setelah rotasi 90 derajat ===");
        displayMatrix();
    }

    // 2-d. Rotate a matrix by 180
    public void rotateBy180() {
        rotateBy90();
        rotateBy90();
        System.out.println("\n=== Matriks setelah rotasi 180 derajat ===");
        displayMatrix();
    }

    // 3-a. Row-wise traversal of matrix
    public void rowWiseTraversal() {
        System.out.print("\nRow-wise traversal: ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j] + " ");
            }
        }
        System.out.println();
    }

    // 3-b. Column-wise traversal of matrix
    public void columnWiseTraversal() {
        System.out.print("\nColumn-wise traversal: ");
        for (int j = 0; j < cols; j++) {
            for (int i = 0; i < rows; i++) {
                System.out.print(matrix[i][j] + " ");
            }
        }
        System.out.println();
    }

    // 4. Print matrix in spiral form
    public void spiralTraversal() {
        System.out.print("\nSpiral traversal: ");
        int top = 0, bottom = rows - 1;
        int left = 0, right = cols - 1;
        
        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) {
                System.out.print(matrix[top][i] + " ");
            }
            top++;
            
            for (int i = top; i <= bottom; i++) {
                System.out.print(matrix[i][right] + " ");
            }
            right--;
            
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    System.out.print(matrix[bottom][i] + " ");
                }
                bottom--;
            }
            
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    System.out.print(matrix[i][left] + " ");
                }
                left++;
            }
        }
        System.out.println();
    }

    // 5. Transpose matrix
    public void transpose() {
        int[][] transposed = new int[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transposed[j][i] = matrix[i][j];
            }
        }
        matrix = transposed;
        int temp = rows;
        rows = cols;
        cols = temp;
        System.out.println("\n=== Matriks setelah transpose ===");
        displayMatrix();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah baris: ");
        int rows = sc.nextInt();
        System.out.print("Masukkan jumlah kolom: ");
        int cols = sc.nextInt();
        
        MatrixOperations mo = new MatrixOperations(rows, cols);
        mo.inputMatrix(sc);
        
        int choice;
        do {
            System.out.println("\n==========================================");
            System.out.println("MENU:");
            System.out.println("1-a. Sort the matrix row-wise");
            System.out.println("1-b. Sort the matrix column-wise");
            System.out.println("2-a. Rotate Matrix Clockwise by 1");
            System.out.println("2-b. Rotate Matrix Counter-Clockwise by 1");
            System.out.println("2-c. Rotate a matrix by 90");
            System.out.println("2-d. Rotate a matrix by 180");
            System.out.println("3-a. Row-wise traversal of matrix");
            System.out.println("3-b. Column-wise traversal of matrix");
            System.out.println("4. Print matrix in spiral form");
            System.out.println("5. Transpose matrix");
            System.out.println("6. Quit");
            System.out.println("==========================================");
            System.out.print("Pilih menu (1-6): ");
            choice = sc.nextInt();
            
            switch (choice) {
                case 1:
                    System.out.print("Pilih (a/b): ");
                    String sub = sc.next();
                    if (sub.equalsIgnoreCase("a")) {
                        mo.sortRowWise();
                    } else if (sub.equalsIgnoreCase("b")) {
                        mo.sortColumnWise();
                    } else {
                        System.out.println("Pilihan tidak valid!");
                    }
                    break;
                case 2:
                    System.out.print("Pilih (a/b/c/d): ");
                    String rot = sc.next();
                    if (rot.equalsIgnoreCase("a")) {
                        mo.rotateClockwiseBy1();
                    } else if (rot.equalsIgnoreCase("b")) {
                        mo.rotateCounterClockwiseBy1();
                    } else if (rot.equalsIgnoreCase("c")) {
                        mo.rotateBy90();
                    } else if (rot.equalsIgnoreCase("d")) {
                        mo.rotateBy180();
                    } else {
                        System.out.println("Pilihan tidak valid!");
                    }
                    break;
                case 3:
                    System.out.print("Pilih (a/b): ");
                    String trav = sc.next();
                    if (trav.equalsIgnoreCase("a")) {
                        mo.rowWiseTraversal();
                    } else if (trav.equalsIgnoreCase("b")) {
                        mo.columnWiseTraversal();
                    } else {
                        System.out.println("Pilihan tidak valid!");
                    }
                    break;
                case 4:
                    mo.spiralTraversal();
                    break;
                case 5:
                    mo.transpose();
                    break;
                case 6:
                    System.out.println("\nTerima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid! Masukkan angka 1-6.");
            }
        } while (choice != 6);
        
        sc.close();
    }
}