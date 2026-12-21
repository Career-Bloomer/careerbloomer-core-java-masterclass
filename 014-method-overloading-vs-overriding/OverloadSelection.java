public class OverloadSelection {
    static String pick(int value) { return "int"; }

    static String pick(long value) { return "long"; }

    static String pick(Object value) { return "Object"; }

    static String pick(String value) { return "String"; }

    public static void main(String[] args) {
        System.out.println(pick(7));
        System.out.println(pick(7L));
        Object text = "Java";
        System.out.println(pick(text));
        System.out.println(pick("Java"));
    }
}
