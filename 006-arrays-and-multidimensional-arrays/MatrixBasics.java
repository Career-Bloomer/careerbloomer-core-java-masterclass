public class MatrixBasics {
    public static void main(String[] args) {
        int[][] stock = {
            {12, 8, 15},
            {5, 9, 2}
        };
        System.out.println("Rows: " + stock.length);
        System.out.println("Columns in row 0: " + stock[0].length);
        System.out.println("Second row, third value: " + stock[1][2]);
    }
}
