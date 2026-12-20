public class InventoryPractice {
    String name;
    int stock;

    void receive(int amount) {
        stock += amount;
    }

    boolean canFulfill(int requested) {
        return requested > 0 && requested <= stock;
    }

    public static void main(String[] args) {
        InventoryPractice bag = new InventoryPractice();
        bag.name = "Bag";
        bag.stock = 4;
        bag.receive(6);

        System.out.println(bag.name + ": " + bag.stock);
        System.out.println("Can fulfill 10: " + bag.canFulfill(10));
    }
}
