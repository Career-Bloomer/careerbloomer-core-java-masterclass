public class RunVsStart {
    public static void main(String[] args) throws Exception {
        String caller = Thread.currentThread().getName();
        Thread worker = new Thread(() ->
            System.out.println(Thread.currentThread().getName().equals(caller)));
        worker.run();
        worker.start();
        worker.join();
    }
}
