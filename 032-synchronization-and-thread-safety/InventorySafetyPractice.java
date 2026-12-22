public class InventorySafetyPractice {
    public static void main(String[] args) throws Exception {
        Stock stock = new Stock();
        boolean[] results = new boolean[2];
        Thread a = new Thread(() -> results[0] = stock.take());
        Thread b = new Thread(() -> results[1] = stock.take());
        a.start(); b.start(); a.join(); b.join();
        System.out.println((results[0] ? 1 : 0) + (results[1] ? 1 : 0));
        System.out.println(stock.remaining());
    }
    static class Stock {
        private int remaining = 1;
        synchronized boolean take() {
            if (remaining == 0) return false;
            remaining--;
            return true;
        }
        synchronized int remaining() { return remaining; }
    }
}
