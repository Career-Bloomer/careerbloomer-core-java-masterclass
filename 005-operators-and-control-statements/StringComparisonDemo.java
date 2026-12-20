public class StringComparisonDemo {
    public static void main(String[] args) {
        String a = new String("STANDARD");
        String b = new String("STANDARD");
        System.out.println(a == b);      // false
        System.out.println(a.equals(b)); // true
        // == compares these references.
        // equals compares the text content.
    }
}
