public class ArrayTraversal {
    public static void main(String[] args) {
        int[] stock = {12, 8, 15, 4};
        for (int i = 0; i < stock.length; i++) {
            System.out.println("Index " + i + ": " + stock[i]);
        }
        int total = 0;
        for (int quantity : stock) {
            total += quantity;
        }
        System.out.println("Total: " + total);
    }
}
