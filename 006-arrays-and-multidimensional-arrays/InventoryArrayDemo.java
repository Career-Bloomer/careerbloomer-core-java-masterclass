public class InventoryArrayDemo {
    public static void main(String[] args) {
        String[] products = {"Pen", "Book", "Bag"};
        int[][] stock = {{12, 8, 15}, {5, 9, 2}};
        for (int col = 0; col < products.length; col++) {
            int total = 0;
            for (int row = 0; row < stock.length; row++) {
                total += stock[row][col];
            }
            System.out.println(products[col] + ": " + total);
        }
    }
}
