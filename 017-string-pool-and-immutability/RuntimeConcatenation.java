public class RuntimeConcatenation {
    public static void main(String[] args) {
        String prefix = "Core";
        String a = "CoreJava";
        String b = prefix + "Java";
        System.out.println(a == b);
        System.out.println(a.equals(b));
    }
}
