public class VirtualStartDemo {
    public static void main(String[] args) throws Exception {
        Thread worker = Thread.startVirtualThread(() ->
            System.out.println(Thread.currentThread().isVirtual()));
        worker.join();
        System.out.println("Complete");
    }
}
