public class InventoryServiceDemo {
    static class Inventory {
        private int stock = 10;

        public boolean sell(int units) {
            if (units <= 0 || units > stock) {
                return false;
            }
            stock -= units;
            return true;
        }

        public int available() { return stock; }
    }

    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        System.out.println(inventory.sell(4));
        System.out.println(inventory.sell(9));
        System.out.println(inventory.available());
    }
}
