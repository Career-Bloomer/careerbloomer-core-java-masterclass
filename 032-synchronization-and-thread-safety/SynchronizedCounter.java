public class SynchronizedCounter {
    public static void main(String[] args) throws Exception {
        Counter counter = new Counter();
        Runnable task = () -> { for (int i = 0; i < 1000; i++) counter.increment(); };
        Thread a = new Thread(task);
        Thread b = new Thread(task);
        a.start(); b.start(); a.join(); b.join();
        System.out.println(counter.value());
    }
    static class Counter {
        private int count;
        synchronized void increment() { count++; }
        synchronized int value() { return count; }
    }
}
