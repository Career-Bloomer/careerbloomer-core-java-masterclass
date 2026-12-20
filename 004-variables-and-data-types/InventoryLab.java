public class InventoryLab {
    public static void main(String[] args) {
        String product = "Notebook";
        int stock = 12;
        int ordered = 4;
        int remaining = stock - ordered;
        boolean enough = stock >= ordered;
        System.out.println("Product: " + product);
        System.out.println("Remaining: " + remaining);
        System.out.println("Enough stock: " + enough);
    }
}
