public class VolatileSignal {
    public static void main(String[] args) throws Exception {
        Signal signal = new Signal();
        Thread worker = new Thread(() -> signal.ready = true);
        worker.start();
        worker.join();
        System.out.println(signal.ready);
    }
    static class Signal {
        volatile boolean ready;
    }
}
