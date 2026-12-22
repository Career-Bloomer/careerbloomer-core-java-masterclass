public class ThreadTypeDemo {
    public static void main(String[] args) throws Exception {
        Thread platform = Thread.ofPlatform().unstarted(() ->
            System.out.println(Thread.currentThread().isVirtual()));
        Thread virtual = Thread.ofVirtual().unstarted(() ->
            System.out.println(Thread.currentThread().isVirtual()));
        platform.start(); platform.join();
        virtual.start(); virtual.join();
    }
}
