public class InventoryDemo {
    public static void main(String[] args) {
        String product = "Notebook";
        int quantity = "three";
        double unitPrice = 12.5;
        boolean inStock = true;
        double total = quantity * unitPrice;
        System.out.println("Product: " + product);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total: " + total);
        System.out.println("In stock: " + inStock);
    }
}
