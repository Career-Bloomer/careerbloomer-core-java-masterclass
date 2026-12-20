public class RuntimeCheck {
    public static void main(String[] args) {
        int feature = Runtime.version().feature();
        System.out.println("Java feature version: " + feature);
        System.out.println("Runtime check complete.");
    }
}
