public class TryCatchDemo {
    public static void main(String[] args) {
        int divisor = 0;
        try {
            System.out.println(12 / divisor);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
        System.out.println("Continue");
    }
}
