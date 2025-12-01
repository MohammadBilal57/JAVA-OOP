public class MagicSquare {

    // Generate and return an n x n magic square. n must be odd.
    public static int[][] generateOddMagicSquare(int n) {
        if (n % 2 == 0) {
            throw new IllegalArgumentException("This method works only for odd n (3,5,7...).");
        }

        int[][] magic = new int[n][n];

        int num = 1;
        int i = 0;             // start row: first row
        int j = n / 2;         // start column: middle column

        while (num <= n * n) {
            magic[i][j] = num; // place current number

            // compute next position (up one row, right one column) with wrap-around
            int nextI = (i - 1 + n) % n;
            int nextJ = (j + 1) % n;

            // if next cell is already filled, move down one from current position
            if (magic[nextI][nextJ] != 0) {
                i = (i + 1) % n;
                // j stays the same
            } else {
                i = nextI;
                j = nextJ;
            }

            num++;
        }

        return magic;
    }

    // Utility: print the magic square
    public static void printSquare(int[][] sq) {
        for (int[] row : sq) {
            for (int val : row) {
                System.out.printf("%4d", val);
            }
            System.out.println();
        }
    }

    // Utility: verify and print sums of rows, columns and diagonals
    public static void verify(int[][] sq) {
        int n = sq.length;
        int magicConstant = n * (n * n + 1) / 2;
        System.out.println("Expected magic constant: " + magicConstant);

        // Row sums
        System.out.print("Row sums: ");
        for (int i = 0; i < n; i++) {
            int s = 0;
            for (int j = 0; j < n; j++) s += sq[i][j];
            System.out.print(s + (i < n - 1 ? ", " : "\n"));
        }

        // Column sums
        System.out.print("Column sums: ");
        for (int j = 0; j < n; j++) {
            int s = 0;
            for (int i = 0; i < n; i++) s += sq[i][j];
            System.out.print(s + (j < n - 1 ? ", " : "\n"));
        }

        // Diagonals
        int diag1 = 0, diag2 = 0;
        for (int i = 0; i < n; i++) {
            diag1 += sq[i][i];
            diag2 += sq[i][n - 1 - i];
        }
        System.out.println("Main diagonal sum: " + diag1);
        System.out.println("Other diagonal sum: " + diag2);
    }

    // Example usage
    public static void main(String[] args) {
        int n = 3; // try 3,5,7,...
        int[][] square = generateOddMagicSquare(n);
        printSquare(square);
        verify(square);
    }
}
