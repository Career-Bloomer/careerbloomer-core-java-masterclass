public class FinallyDemo {
    static void process(int divisor) {
        try {
            System.out.println(10 / divisor);
        } catch (ArithmeticException e) {
            System.out.println("Failed");
        } finally {
            System.out.println("Finished processing");
        }
    }

    public static void main(String[] args) {
        process(2);
        process(0);
    }
}
