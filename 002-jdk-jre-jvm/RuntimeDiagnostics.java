public class RuntimeDiagnostics {
    public static void main(String[] args) {
        int feature = Runtime.version().feature();
        System.out.println("Java feature: " + feature);
        System.out.println("Java 21 compatible for this lab: " + (feature >= 21));
    }
}
