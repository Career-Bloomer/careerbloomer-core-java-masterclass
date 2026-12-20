public class InventoryPractice {
    public static void main(String[] args) {
        String product = "Notebook";
        int quantity = 6;
        double unitPrice = 7.5;
        boolean inStock = false;
        double total = quantity * unitPrice;
        System.out.println("Product: " + product);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total: " + total);
        System.out.println("In stock: " + inStock);
    }
}
