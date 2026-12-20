public class InventoryItem {
    String name;
    int stock;

    void receive(int amount) {
        stock += amount;
    }

    boolean canFulfill(int requested) {
        return requested > 0 && requested <= stock;
    }

    void showStock() {
        System.out.println(name + ": " + stock);
    }

    public static void main(String[] args) {
        InventoryItem pen = new InventoryItem();
        pen.name = "Pen";
        pen.stock = 12;
        InventoryItem book = new InventoryItem();
        book.name = "Book";
        book.stock = 8;

        pen.receive(5);
        pen.showStock();
        book.showStock();
        System.out.println("Book can fulfill 10: " + book.canFulfill(10));
    }
}
