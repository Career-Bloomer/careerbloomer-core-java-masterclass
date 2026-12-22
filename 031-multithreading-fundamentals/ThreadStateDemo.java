public class ThreadStateDemo {
    public static void main(String[] args) throws Exception {
        Thread worker = new Thread(() -> {});
        System.out.println(worker.getState());
        worker.start();
        worker.join();
        System.out.println(worker.getState());
    }
}
