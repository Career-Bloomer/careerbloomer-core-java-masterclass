public class InventoryAccount {
    private int stock;

    InventoryAccount(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("Negative stock");
        }
        this.stock = stock;
    }

    public int getStock() {
        return stock;
    }

    public boolean receive(int amount) {
        if (amount <= 0 || amount > Integer.MAX_VALUE - stock) {
            return false;
        }
        stock += amount;
        return true;
    }

    public boolean sell(int amount) {
        if (amount <= 0 || amount > stock) {
            return false;
        }
        stock -= amount;
        return true;
    }

    public static void main(String[] args) {
        InventoryAccount item = new InventoryAccount(12);
        System.out.println(item.receive(5));
        System.out.println(item.sell(4));
        System.out.println(item.sell(20));
        System.out.println("Stock: " + item.getStock());
    }
}
