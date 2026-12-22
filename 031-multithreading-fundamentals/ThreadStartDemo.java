public class ThreadStartDemo {
    public static void main(String[] args) throws Exception {
        Thread worker = new Thread(() -> System.out.println("Worker"));
        worker.start();
        worker.join();
        System.out.println("Complete");
    }
}
