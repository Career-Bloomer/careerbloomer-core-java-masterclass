public class ThreadPractice {
    public static void main(String[] args) throws Exception {
        int[] totals = new int[2];
        Thread first = new Thread(() -> totals[0] = 20 + 30);
        Thread second = new Thread(() -> totals[1] = 40 + 10);
        first.start();
        second.start();
        first.join();
        second.join();
        System.out.println(totals[0] + totals[1]);
    }
}
