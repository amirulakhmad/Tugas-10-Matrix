class MatrixOperations:
    def __init__(self, rows, cols):
        self.rows = rows
        self.cols = cols
        self.matrix = [[0 for _ in range(cols)] for _ in range(rows)]
    
    def input_matrix(self):
        print(f"Masukkan elemen matriks ({self.rows} x {self.cols}):")
        for i in range(self.rows):
            for j in range(self.cols):
                self.matrix[i][j] = int(input(f"Elemen [{i}][{j}]: "))
    
    def display_matrix(self):
        for i in range(self.rows):
            for j in range(self.cols):
                print(f"{self.matrix[i][j]}\t", end="")
            print()
    
    def sort_row_wise(self):
        for i in range(self.rows):
            self.matrix[i].sort()
        print("\n=== Matriks setelah sorting row-wise ===")
        self.display_matrix()
    
    def sort_column_wise(self):
        for j in range(self.cols):
            column = [self.matrix[i][j] for i in range(self.rows)]
            column.sort()
            for i in range(self.rows):
                self.matrix[i][j] = column[i]
        print("\n=== Matriks setelah sorting column-wise ===")
        self.display_matrix()
    
    def rotate_clockwise_by_1(self):
        if self.rows == 0 or self.cols == 0:
            return
        
        top, bottom = 0, self.rows - 1
        left, right = 0, self.cols - 1
        
        while top < bottom and left < right:
            prev = self.matrix[top + 1][left]
            
            for i in range(left, right + 1):
                curr = self.matrix[top][i]
                self.matrix[top][i] = prev
                prev = curr
            top += 1
            
            for i in range(top, bottom + 1):
                curr = self.matrix[i][right]
                self.matrix[i][right] = prev
                prev = curr
            right -= 1
            
            if top <= bottom:
                for i in range(right, left - 1, -1):
                    curr = self.matrix[bottom][i]
                    self.matrix[bottom][i] = prev
                    prev = curr
                bottom -= 1
            
            if left <= right:
                for i in range(bottom, top - 1, -1):
                    curr = self.matrix[i][left]
                    self.matrix[i][left] = prev
                    prev = curr
                left += 1
        
        print("\n=== Matriks setelah rotasi clockwise 1 langkah ===")
        self.display_matrix()
    
    def rotate_counter_clockwise_by_1(self):
        for _ in range(3):
            self.rotate_clockwise_by_1()
        print("\n=== Matriks setelah rotasi counter-clockwise 1 langkah ===")
        self.display_matrix()
    
    def rotate_by_90(self):
        rotated = [[0 for _ in range(self.rows)] for _ in range(self.cols)]
        for i in range(self.rows):
            for j in range(self.cols):
                rotated[j][self.rows - 1 - i] = self.matrix[i][j]
        self.matrix = rotated
        self.rows, self.cols = self.cols, self.rows
        print("\n=== Matriks setelah rotasi 90 derajat ===")
        self.display_matrix()
    
    def rotate_by_180(self):
        self.rotate_by_90()
        self.rotate_by_90()
        print("\n=== Matriks setelah rotasi 180 derajat ===")
        self.display_matrix()
    
    def row_wise_traversal(self):
        print("\nRow-wise traversal:", end=" ")
        for i in range(self.rows):
            for j in range(self.cols):
                print(self.matrix[i][j], end=" ")
        print()
    
    def column_wise_traversal(self):
        print("\nColumn-wise traversal:", end=" ")
        for j in range(self.cols):
            for i in range(self.rows):
                print(self.matrix[i][j], end=" ")
        print()
    
    def spiral_traversal(self):
        print("\nSpiral traversal:", end=" ")
        top, bottom = 0, self.rows - 1
        left, right = 0, self.cols - 1
        
        while top <= bottom and left <= right:
            for i in range(left, right + 1):
                print(self.matrix[top][i], end=" ")
            top += 1
            
            for i in range(top, bottom + 1):
                print(self.matrix[i][right], end=" ")
            right -= 1
            
            if top <= bottom:
                for i in range(right, left - 1, -1):
                    print(self.matrix[bottom][i], end=" ")
                bottom -= 1
            
            if left <= right:
                for i in range(bottom, top - 1, -1):
                    print(self.matrix[i][left], end=" ")
                left += 1
        print()
    
    def transpose(self):
        transposed = [[0 for _ in range(self.rows)] for _ in range(self.cols)]
        for i in range(self.rows):
            for j in range(self.cols):
                transposed[j][i] = self.matrix[i][j]
        self.matrix = transposed
        self.rows, self.cols = self.cols, self.rows
        print("\n=== Matriks setelah transpose ===")
        self.display_matrix()


def main():
    print("=== PROGRAM OPERASI MATRIKS ===")
    rows = int(input("Masukkan jumlah baris: "))
    cols = int(input("Masukkan jumlah kolom: "))
    
    mo = MatrixOperations(rows, cols)
    mo.input_matrix()
    
    while True:
        print("\n" + "="*42)
        print("MENU:")
        print("1-a. Sort the matrix row-wise")
        print("1-b. Sort the matrix column-wise")
        print("2-a. Rotate Matrix Clockwise by 1")
        print("2-b. Rotate Matrix Counter-Clockwise by 1")
        print("2-c. Rotate a matrix by 90")
        print("2-d. Rotate a matrix by 180")
        print("3-a. Row-wise traversal of matrix")
        print("3-b. Column-wise traversal of matrix")
        print("4. Print matrix in spiral form")
        print("5. Transpose matrix")
        print("6. Quit")
        print("="*42)
        
        choice = input("Pilih menu (1-6): ")
        
        if choice == '1':
            sub = input("Pilih (a/b): ").lower()
            if sub == 'a':
                mo.sort_row_wise()
            elif sub == 'b':
                mo.sort_column_wise()
            else:
                print("Pilihan tidak valid!")
        elif choice == '2':
            rot = input("Pilih (a/b/c/d): ").lower()
            if rot == 'a':
                mo.rotate_clockwise_by_1()
            elif rot == 'b':
                mo.rotate_counter_clockwise_by_1()
            elif rot == 'c':
                mo.rotate_by_90()
            elif rot == 'd':
                mo.rotate_by_180()
            else:
                print("Pilihan tidak valid!")
        elif choice == '3':
            trav = input("Pilih (a/b): ").lower()
            if trav == 'a':
                mo.row_wise_traversal()
            elif trav == 'b':
                mo.column_wise_traversal()
            else:
                print("Pilihan tidak valid!")
        elif choice == '4':
            mo.spiral_traversal()
        elif choice == '5':
            mo.transpose()
        elif choice == '6':
            print("\nTerima kasih!")
            break
        else:
            print("Pilihan tidak valid! Masukkan angka 1-6.")


if __name__ == "__main__":
    main()