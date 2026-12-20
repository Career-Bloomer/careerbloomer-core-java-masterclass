public class StockItem {
    int quantity;

    void addStock(int amount) {
        quantity += amount;
    }

    int currentStock() {
        return quantity;
    }

    public static void main(String[] args) {
        StockItem item = new StockItem();
        item.quantity = 12;
        item.addStock(5);
        System.out.println(item.currentStock());
    }
}
