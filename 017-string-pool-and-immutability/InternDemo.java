public class InternDemo {
    public static void main(String[] args) {
        String a = "core";
        String b = new String("core");
        String canonical = b.intern();
        System.out.println(a == canonical);
        System.out.println(b == canonical);
    }
}
