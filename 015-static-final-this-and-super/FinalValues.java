public class FinalValues {
    static final int MAX_STOCK = 100;

    final int initialStock;
    final int[] quantities = {4, 6};

    FinalValues(int initialStock) {
        this.initialStock = initialStock;
    }

    public static void main(String[] args) {
        FinalValues item = new FinalValues(12);
        item.quantities[0] = 9;
        System.out.println(MAX_STOCK);
        System.out.println(item.initialStock);
        System.out.println(item.quantities[0]);
    }
}
