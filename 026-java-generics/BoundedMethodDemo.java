public class BoundedMethodDemo {
    public static void main(String[] args) throws Exception {
        System.out.println(doubleValue(5));
        System.out.println(doubleValue(2.5));
        System.out.println(first("Java", "Python"));
    }
    static <T extends Number> double doubleValue(T value) {
        return value.doubleValue() * 2;
    }
    static <T> T first(T a, T b) {
        return a;
    }
}
