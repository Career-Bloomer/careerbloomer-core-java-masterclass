public class ReorderLab {
    public static void main(String[] args) {
        String[] products = {"Pen", "Book", "Bag"};
        int[] stock = {3, 12, 5};
        int threshold = 6;
        for (int i = 0; i < stock.length; i++) {
            if (stock[i] < threshold) {
                System.out.println("Reorder: " + products[i]);
            }
        }
    }
}
