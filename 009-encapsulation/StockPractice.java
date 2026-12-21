public class StockPractice {
    private int stock = 10;

    public boolean sell(int amount) {
        if (amount <= 0 || amount > stock) {
            return false;
        }
        stock -= amount;
        return true;
    }

    public int getStock() {
        return stock;
    }

    public static void main(String[] args) {
        StockPractice item = new StockPractice();
        System.out.println(item.sell(4));
        System.out.println(item.sell(8));
        System.out.println(item.getStock());
    }
}
