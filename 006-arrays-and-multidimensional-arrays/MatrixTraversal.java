public class MatrixTraversal {
    public static void main(String[] args) {
        int[][] stock = {{12, 8, 15}, {5, 9, 2}};
        for (int row = 0; row < stock.length; row++) {
            int total = 0;
            for (int col = 0; col < stock[row].length; col++) {
                total += stock[row][col];
            }
            System.out.println("Row " + row + ": " + total);
        }
    }
}
